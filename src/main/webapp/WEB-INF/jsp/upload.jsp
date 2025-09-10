<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>PDF Upload</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="card shadow-lg">
        <div class="card-header bg-primary text-white">
            <h4 class="mb-0">Upload PDF</h4>
        </div>
        <div class="card-body">
            <form method="post" action="/api/pdf/upload" enctype="multipart/form-data">
                <div class="mb-3">
                    <label for="processId" class="form-label">Process ID</label>
                    <input type="number" class="form-control" id="processId" name="processId" placeholder="Enter process id" required>
                </div>

                <div class="mb-3">
                    <label for="formId" class="form-label">Form ID</label>
                    <input type="number" class="form-control" id="formId" name="formId" placeholder="Enter form id" required>
                </div>

                <div class="mb-3">
                    <label for="file" class="form-label">Choose PDF File</label>
                    <input type="file" class="form-control" id="file" name="file" accept="application/pdf" required>
                </div>

                <button type="submit" class="btn btn-success">Upload</button>
            </form>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
