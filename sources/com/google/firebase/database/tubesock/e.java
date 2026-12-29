package com.google.firebase.database.tubesock;

import android.util.Base64;
import java.net.URI;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: WebSocketHandshake.java */
/* JADX INFO: loaded from: classes.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private URI f8999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f9000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f9001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, String> f9002d;

    public e(URI uri, String str, Map<String, String> map) {
        this.f8999a = null;
        this.f9000b = null;
        this.f9001c = null;
        this.f9002d = null;
        this.f8999a = uri;
        this.f9000b = str;
        this.f9002d = map;
        this.f9001c = a();
    }

    private String a() {
        byte[] bArr = new byte[16];
        for (int i = 0; i < 16; i++) {
            bArr[i] = (byte) d(0, 255);
        }
        return Base64.encodeToString(bArr, 2);
    }

    private String b(LinkedHashMap<String, String> linkedHashMap) {
        String str = new String();
        for (String str2 : linkedHashMap.keySet()) {
            str = str + str2 + ": " + linkedHashMap.get(str2) + "\r\n";
        }
        return str;
    }

    private int d(int i, int i2) {
        double dRandom = Math.random();
        double d2 = i2;
        Double.isNaN(d2);
        double d3 = i;
        Double.isNaN(d3);
        return (int) ((dRandom * d2) + d3);
    }

    public byte[] c() {
        String path = this.f8999a.getPath();
        String query = this.f8999a.getQuery();
        StringBuilder sb = new StringBuilder();
        sb.append(path);
        sb.append(query == null ? BuildConfig.FLAVOR : "?" + query);
        String string = sb.toString();
        String host = this.f8999a.getHost();
        if (this.f8999a.getPort() != -1) {
            host = host + ":" + this.f8999a.getPort();
        }
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("Host", host);
        linkedHashMap.put("Upgrade", "websocket");
        linkedHashMap.put("Connection", "Upgrade");
        linkedHashMap.put("Sec-WebSocket-Version", "13");
        linkedHashMap.put("Sec-WebSocket-Key", this.f9001c);
        String str = this.f9000b;
        if (str != null) {
            linkedHashMap.put("Sec-WebSocket-Protocol", str);
        }
        Map<String, String> map = this.f9002d;
        if (map != null) {
            for (String str2 : map.keySet()) {
                if (!linkedHashMap.containsKey(str2)) {
                    linkedHashMap.put(str2, this.f9002d.get(str2));
                }
            }
        }
        byte[] bytes = ((("GET " + string + " HTTP/1.1\r\n") + b(linkedHashMap)) + "\r\n").getBytes(Charset.defaultCharset());
        byte[] bArr = new byte[bytes.length];
        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        return bArr;
    }

    public void e(HashMap<String, String> map) {
        if (!"websocket".equals(map.get("upgrade"))) {
            throw new WebSocketException("connection failed: missing header field in server handshake: Upgrade");
        }
        if (!"upgrade".equals(map.get("connection"))) {
            throw new WebSocketException("connection failed: missing header field in server handshake: Connection");
        }
    }

    public void f(String str) {
        int i = Integer.parseInt(str.substring(9, 12));
        if (i == 407) {
            throw new WebSocketException("connection failed: proxy authentication not supported");
        }
        if (i == 404) {
            throw new WebSocketException("connection failed: 404 not found");
        }
        if (i == 101) {
            return;
        }
        throw new WebSocketException("connection failed: unknown status code " + i);
    }
}
