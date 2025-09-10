<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Executive Page</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
    <style>
        .page-container { position: relative; display:inline-block; margin: 10px; }
        .highlight { position:absolute; border:2px dashed red; pointer-events:none; }
    </style>
</head>
<body class="p-4">
<div class="container">
    <h3>Executive - Fetch & Highlight</h3>
    <div class="mb-3">
        <label>Process ID</label><input id="processId" class="form-control" value="49"/>
    </div>
    <div class="mb-3">
        <label>Form ID</label><input id="formId" class="form-control" value="20"/>
    </div>
    <div class="mb-3">
        <label>PDF ID</label><input id="pdfId" class="form-control"/>
    </div>
    <button id="fetchBtn" class="btn btn-primary">Fetch & Render</button>
    <div id="pages" class="mt-3"></div>
</div>

<script>
    document.getElementById('fetchBtn').addEventListener('click', async () => {
        const processId = document.getElementById('processId').value;
        const formId = document.getElementById('formId').value;
        const pdfId = document.getElementById('pdfId').value;
        if (!processId || !formId || !pdfId) return alert('Enter processId, formId and pdfId');

        const res = await fetch('/app_admin/api/fetch-create-table/', {
            method:'POST',
            headers: {'Content-Type':'application/json'},
            body: JSON.stringify({ processId: Number(processId), formId: Number(formId) })
        });
        const arr = await res.json();
        // render images from /pdf/image/{pdfId}/page_{n}.png
        const pagesDiv = document.getElementById('pages');
        pagesDiv.innerHTML = '';
        for (const item of arr) {
            const page = item.annotation.page;
            const bbox = item.annotation.bbox;
            const imgUrl = `/pdf/image/${pdfId}/page_${page}.png`;
            try {
                const r = await fetch(imgUrl);
                if (!r.ok) continue;
                const blob = await r.blob();
                const url = URL.createObjectURL(blob);

                const container = document.createElement('div');
                container.className = 'page-container';

                const img = document.createElement('img');
                img.src = url;
                img.onload = () => {
                    container.style.width = img.width + 'px';
                    container.style.height = img.height + 'px';
                    // create highlight
                    const h = document.createElement('div');
                    h.className = 'highlight';
                    // if bbox is object with x1,y1,x2,y2
                    let x1 = 0, y1=0, x2=0, y2=0;
                    if (typeof bbox === 'object') {
                        x1 = bbox.x1; y1 = bbox.y1; x2 = bbox.x2; y2 = bbox.y2;
                    } else {
                        // try parse as array
                        try {
                            const parsed = JSON.parse(item.annotation.bbox || '[]');
                            x1 = parsed[0]; y1=parsed[1]; x2=parsed[2]; y2=parsed[3];
                        } catch(e) {}
                    }
                    h.style.left = x1 + 'px';
                    h.style.top = y1 + 'px';
                    h.style.width = (x2 - x1) + 'px';
                    h.style.height = (y2 - y1) + 'px';
                    container.appendChild(h);
                };
                container.appendChild(img);
                pagesDiv.appendChild(container);
            } catch(e){}
        }
    });
</script>
</body>
</html>
