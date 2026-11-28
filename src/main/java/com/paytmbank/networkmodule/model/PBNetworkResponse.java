package com.paytmbank.networkmodule.model;

import java.io.InputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class PBNetworkResponse implements Serializable {
    public final List<PBNetworkHeader> allHeaders;
    public boolean cacheHit;
    public long contentLength;
    public final byte[] data;
    public final Map<String, String> headers;
    public InputStream inputStream;
    public final long networkTimeMs;
    public final boolean notModified;
    public final int statusCode;

    @Deprecated
    public PBNetworkResponse(int i10, byte[] bArr, Map<String, String> map, boolean z10, long j10) {
        this(i10, bArr, map, toAllHeaderList(map), z10, j10);
    }

    private static List<PBNetworkHeader> toAllHeaderList(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        if (map.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(new PBNetworkHeader(entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }

    private static Map<String, String> toHeaderMap(List<PBNetworkHeader> list) {
        if (list == null) {
            return null;
        }
        if (list.isEmpty()) {
            return Collections.EMPTY_MAP;
        }
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (PBNetworkHeader pBNetworkHeader : list) {
            treeMap.put(pBNetworkHeader.getName(), pBNetworkHeader.getValue());
        }
        return treeMap;
    }

    public void setCacheHit(Boolean bool) {
        this.cacheHit = bool.booleanValue();
    }

    public String toString() {
        return "NetworkResponse\n{ statusCode: " + this.statusCode + " | data: " + this.data.toString() + " | notModified: " + this.notModified + " | networkTimeMs: " + this.networkTimeMs + " | allHeaders: " + this.headers.toString() + " }";
    }

    public PBNetworkResponse(int i10, byte[] bArr, boolean z10, long j10, Map<String, String> map, List<PBNetworkHeader> list) {
        this(i10, bArr, map, list, z10, j10);
    }

    @Deprecated
    public PBNetworkResponse(int i10, byte[] bArr, Map<String, String> map, boolean z10) {
        this(i10, bArr, map, z10, 0L);
    }

    public PBNetworkResponse(byte[] bArr) {
        this(200, bArr, Collections.EMPTY_MAP, false, 0L);
    }

    @Deprecated
    public PBNetworkResponse(byte[] bArr, Map<String, String> map) {
        this(200, bArr, map, false, 0L);
    }

    private PBNetworkResponse(int i10, byte[] bArr, Map<String, String> map, List<PBNetworkHeader> list, boolean z10, long j10) {
        this.cacheHit = false;
        this.inputStream = null;
        this.contentLength = 0L;
        this.statusCode = i10;
        this.data = bArr;
        this.headers = map;
        if (list == null) {
            this.allHeaders = null;
        } else {
            this.allHeaders = Collections.unmodifiableList(list);
        }
        this.notModified = z10;
        this.networkTimeMs = j10;
    }
}
