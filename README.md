# Coffee counter

Calculate the cost of 1 to 10 items. No database or external dependencies.

## Run with JDK 17 or 21

Open a terminal in the folder containing App.java and run

```bash
java App.java
```

Keep this terminal open. Ctrl+C stops the demo. Test from another terminal on the same machine.

```bash
curl "http://127.0.0.1:9002/?qty=3"
```

Expect ₹435 in the HTML. The Java process listens only on localhost.

## Connect to Nginx on Amazon Linux

Assumes Nginx already listens on 8009. Use `sudo nginx -T` to locate the active configuration.
Copy the contents of proxy.conf into the existing server block with listen 8009 in /etc/nginx/nginx.conf or its included file. Preserve existing settings and use an unused path.

```bash
sudo nginx -t && sudo systemctl reload nginx
curl "http://127.0.0.1:8009/coffee/?qty=3"
```

Open http://YOUR_EC2_IP:8009/coffee/ in your browser. Keep the trailing slash. For a 502 error, check the direct Java URL and the proxy error log. Keep App.java outside the public web directory.
