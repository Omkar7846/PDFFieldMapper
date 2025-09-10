<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>PDF Mapping</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
    <style>
        .page-container { position: relative; display:inline-block; margin: 10px; }
        .overlay { position:absolute; left:0; top:0; pointer-events: none; }
        canvas { border:1px solid #ddd; display:block; }
    </style>
</head>
<body class="p-4">
<div class="container">
    <h3>Interactive Field Mapping</h3>

    <div class="mb-3">
        <label>PDF ID</label>
        <input type="number" id="pdfId" class="form-control" placeholder="Enter pdfId (from upload)"/>
    </div>
    <div class="mb-3">
        <button class="btn btn-primary" id="loadBtn">Load Pages</button>
    </div>

    <div id="pages" class="d-flex flex-wrap"></div>

    <hr/>
    <h5>Selected Fields (to save)</h5>
    <pre id="payloadPreview"></pre>
    <button class="btn btn-success" id="saveAll">Save All Annotations</button>
    <div id="saveResult" class="mt-2"></div>
</div>

<script>
    let pdfFolder = null;
    let pages = []; // {pageNo, img, canvas, rects:[]}
    let currentRect = null;
    let annotations = []; // to save

    document.getElementById('loadBtn').addEventListener('click', async () => {
        const pid = document.getElementById('pdfId').value;
        if (!pid) return alert('Enter pdfId');
        // We don't have API listing images. We'll try page_1..page_20 exist.
        const pagesDiv = document.getElementById('pages');
        pagesDiv.innerHTML = '';
        pages = [];
        // try to load up to 10 pages
        for (let i=1;i<=10;i++){
            const url = `/pdf/image/${pid}/page_${i}.png`;
            try {
                const res = await fetch(url);
                if (!res.ok) break;
                const blob = await res.blob();
                const imgUrl = URL.createObjectURL(blob);
                const container = document.createElement('div');
                container.className = 'page-container';
                const img = document.createElement('img');
                img.src = imgUrl;
                img.style.maxWidth = '600px';
                img.dataset.page = i;
                container.appendChild(img);

                const canvas = document.createElement('canvas');
                canvas.width = img.width || 600;
                canvas.height = img.height || 800;
                canvas.style.position = 'absolute';
                canvas.style.left = '0';
                canvas.style.top = '0';
                canvas.style.pointerEvents = 'auto';
                canvas.width = 600; // will be resized below
                container.appendChild(canvas);

                pagesDiv.appendChild(container);

                // wait image load to set canvas size
                img.onload = () => {
                    canvas.width = img.width;
                    canvas.height = img.height;
                    canvas.style.width = img.width + 'px';
                    canvas.style.height = img.height + 'px';
                };

                attachCanvasEvents(canvas, i, img);
                pages.push({pageNo:i, img, canvas, rects:[]});
            } catch (e) {
                break;
            }
        }
        if (pages.length === 0) alert('No pages found for this pdfId');
    });

    function attachCanvasEvents(canvas, pageNo, img) {
        const ctx = canvas.getContext('2d');
        let startX=0, startY=0, drawing=false;
        canvas.addEventListener('mousedown', (e) => {
            drawing=true;
            const r = canvas.getBoundingClientRect();
            startX = Math.round((e.clientX - r.left));
            startY = Math.round((e.clientY - r.top));
        });
        canvas.addEventListener('mousemove', (e) => {
            if (!drawing) return;
            const r = canvas.getBoundingClientRect();
            const x = Math.round((e.clientX - r.left));
            const y = Math.round((e.clientY - r.top));
            const w = x - startX;
            const h = y - startY;
            ctx.clearRect(0,0,canvas.width,canvas.height);
            drawAllRectsForCanvas(ctx, pageNo);
            ctx.strokeStyle = 'red';
            ctx.lineWidth = 2;
            ctx.strokeRect(startX, startY, w, h);
        });
        canvas.addEventListener('mouseup', async (e) => {
            if (!drawing) return;
            drawing=false;
            const r = canvas.getBoundingClientRect();
            const endX = Math.round((e.clientX - r.left));
            const endY = Math.round((e.clientY - r.top));
            const x1 = Math.min(startX, endX);
            const y1 = Math.min(startY, endY);
            const x2 = Math.max(startX, endX);
            const y2 = Math.max(startY, endY);

            // ask user for field_name & field_header & type
            const fieldName = prompt("Field name (e.g. Bar_Code):");
            if (!fieldName) return;
            const fieldHeader = prompt("Field header (label):", fieldName);
            const fieldType = prompt("Field type (CharField/DateField):", "CharField");
            // record annotation (we'll capture process/form/scale later)
            annotations.push({
                process: 49,
                formId: 20,
                fieldId: Math.floor(Math.random()*100000),
                fieldName,
                fieldHeader,
                bbox: [x1, y1, x2, y2],
                page: pageNo,
                scale: 1.0,
                fieldType,
                metadata: { required: false }
            });
            updatePayloadPreview();
            // draw persisted rect
            ctx.clearRect(0,0,canvas.width,canvas.height);
            drawAllRectsForCanvas(ctx, pageNo);
        });
    }

    function drawAllRectsForCanvas(ctx, pageNo) {
        // draw all rects from annotations for given page
        ctx.lineWidth = 2;
        ctx.strokeStyle = 'lime';
        annotations.filter(a => a.page === pageNo).forEach(a => {
            const [x1,y1,x2,y2] = a.bbox;
            ctx.strokeRect(x1,y1, x2-x1, y2-y1);
        });
    }

    function updatePayloadPreview(){
        document.getElementById('payloadPreview').innerText = JSON.stringify(annotations, null, 2);
    }

    document.getElementById('saveAll').addEventListener('click', async () => {
        const pid = document.getElementById('pdfId').value;
        if (!pid) return alert('Enter pdfId');
        if (annotations.length === 0) return alert('No annotations to save');
        const res = await fetch(`/api/pdf-annotation-mappings/bulk?pdfId=${pid}`, {
            method: 'POST',
            headers: {'Content-Type':'application/json'},
            body: JSON.stringify(annotations)
        });
        const json = await res.json();
        document.getElementById('saveResult').innerText = JSON.stringify(json, null, 2);
    });

</script>
</body>
</html>
