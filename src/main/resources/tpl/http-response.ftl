<html>
<head>
    <meta http-equiv="content-type" content="text/html; charset = UTF-8">
    <style>
        body { font-family: monospace; margin: 4px; font-size: 12px; color: #333; }
        .top { margin-bottom: 6px; }
        .ok { background: #4CAF50; color: #fff; padding: 2px 6px; border-radius: 3px; font-weight: bold; }
        .err { background: #F44336; color: #fff; padding: 2px 6px; border-radius: 3px; font-weight: bold; }
        pre { margin: 0; padding: 6px; background: #f8f9fa; border: 1px solid #e0e0e0; border-radius: 4px; white-space: pre-wrap; }
        .key { color: #0451a5; font-weight: bold; }
        .str { color: #0b7500; }
        .num { color: #b54708; }
        .bool { color: #9c27b0; font-weight: bold; }
    </style>
</head>
<body>
<div class="top">
    <b>Status:</b>
    <#if (data.responseCode < 400)>
        <span class="ok">${data.responseCode}</span>
    <#else>
        <span class="err">${data.responseCode}</span>
    </#if>
</div>

<#if data.body??>
    <pre id="json">${data.body}</pre>
    <script>
        const el = document.getElementById('json');
        el.innerHTML = el.innerHTML.replace(/("(\\u[a-zA-Z0-9]{4}|\\[^u]|[^\\"])*"(\s*:)?|\b(true|false|null)\b|-?\d+(?:\.\d*)?(?:[eE][+\-]?\d+)?)/g, function (match) {
            let cls = 'num';
            if (/^"/.test(match)) {
                cls = /:$/.test(match) ? 'key' : 'str';
            } else if (/true|false|null/.test(match)) {
                cls = 'bool';
            }
            return '<span class="' + cls + '">' + match + '</span>';
        });
    </script>
</#if>
</body>
</html>
