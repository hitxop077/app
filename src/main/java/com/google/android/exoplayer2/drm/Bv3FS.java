package com.google.android.exoplayer2.drm;

import android.net.Uri;
import android.text.TextUtils;
import ay2txtgj.NUIvmoc;
import ay2txtgj.PGzD6265;
import ay2txtgj.RNKsLmd;
import ay2txtgj.VI3TfJlk;
import com.google.android.exoplayer2.O5Z56VT6;
import com.google.common.collect.QeEV5ji;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import t3jmd7k.YcaGN;
import zy642j.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Bv3FS implements VVpVRy {
    public final String aXYSYCVY;
    public final boolean eLbhX59K;
    public final PGzD6265.AAnYcst eszJ2B0a;
    public final Map zDWsfFRp;

    public Bv3FS(String str, boolean z10, PGzD6265.AAnYcst aAnYcst) {
        t3jmd7k.MY3jR.eszJ2B0a((z10 && TextUtils.isEmpty(str)) ? false : true);
        this.eszJ2B0a = aAnYcst;
        this.aXYSYCVY = str;
        this.eLbhX59K = z10;
        this.zDWsfFRp = new HashMap();
    }

    public static byte[] eLbhX59K(PGzD6265.AAnYcst aAnYcst, String str, byte[] bArr, Map map) throws RkdvoZ {
        RNKsLmd rNKsLmd = new RNKsLmd(aAnYcst.eszJ2B0a());
        NUIvmoc nUIvmocEszJ2B0a = new NUIvmoc.AAnYcst().rjljd6i(str).ivfTYNl(map).zDWsfFRp(2).eLbhX59K(bArr).aXYSYCVY(1).eszJ2B0a();
        int i10 = 0;
        NUIvmoc nUIvmocEszJ2B0a2 = nUIvmocEszJ2B0a;
        while (true) {
            try {
                VI3TfJlk vI3TfJlk = new VI3TfJlk(rNKsLmd, nUIvmocEszJ2B0a2);
                try {
                    try {
                        byte[] bArrO2Yc6s8 = YcaGN.o2Yc6s8(vI3TfJlk);
                        YcaGN.uTIfLNK0(vI3TfJlk);
                        return bArrO2Yc6s8;
                    } catch (Throwable th2) {
                        YcaGN.uTIfLNK0(vI3TfJlk);
                        throw th2;
                    }
                } catch (PGzD6265.N1vNRFSd e10) {
                    String strZDWsfFRp = zDWsfFRp(e10, i10);
                    if (strZDWsfFRp == null) {
                        throw e10;
                    }
                    i10++;
                    nUIvmocEszJ2B0a2 = nUIvmocEszJ2B0a2.eszJ2B0a().rjljd6i(strZDWsfFRp).eszJ2B0a();
                    YcaGN.uTIfLNK0(vI3TfJlk);
                }
            } catch (Exception e11) {
                throw new RkdvoZ(nUIvmocEszJ2B0a, (Uri) t3jmd7k.MY3jR.ivfTYNl(rNKsLmd.mTWLV()), rNKsLmd.eLbhX59K(), rNKsLmd.yxejkub(), e11);
            }
        }
    }

    public static String zDWsfFRp(PGzD6265.N1vNRFSd n1vNRFSd, int i10) {
        Map<String, List<String>> map;
        List<String> list;
        int i11 = n1vNRFSd.responseCode;
        if ((i11 != 307 && i11 != 308) || i10 >= 5 || (map = n1vNRFSd.headerFields) == null || (list = map.get("Location")) == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    @Override // com.google.android.exoplayer2.drm.VVpVRy
    public byte[] aXYSYCVY(UUID uuid, JQAVH.LNd998w lNd998w) {
        String strAXYSYCVY = lNd998w.aXYSYCVY();
        String strETQUrp = YcaGN.eTQUrp(lNd998w.eszJ2B0a());
        StringBuilder sb2 = new StringBuilder(String.valueOf(strAXYSYCVY).length() + 15 + String.valueOf(strETQUrp).length());
        sb2.append(strAXYSYCVY);
        sb2.append("&signedRequest=");
        sb2.append(strETQUrp);
        return eLbhX59K(this.eszJ2B0a, sb2.toString(), null, Collections.EMPTY_MAP);
    }

    @Override // com.google.android.exoplayer2.drm.VVpVRy
    public byte[] eszJ2B0a(UUID uuid, JQAVH.MY3jR mY3jR) throws RkdvoZ {
        String str;
        String strAXYSYCVY = mY3jR.aXYSYCVY();
        if (this.eLbhX59K || TextUtils.isEmpty(strAXYSYCVY)) {
            strAXYSYCVY = this.aXYSYCVY;
        }
        if (TextUtils.isEmpty(strAXYSYCVY)) {
            NUIvmoc.AAnYcst aAnYcst = new NUIvmoc.AAnYcst();
            Uri uri = Uri.EMPTY;
            throw new RkdvoZ(aAnYcst.oZ7qYn(uri).eszJ2B0a(), uri, QeEV5ji.of(), 0L, new IllegalStateException("No license URL"));
        }
        HashMap map = new HashMap();
        UUID uuid2 = O5Z56VT6.ivfTYNl;
        if (uuid2.equals(uuid)) {
            str = "text/xml";
        } else {
            str = O5Z56VT6.eLbhX59K.equals(uuid) ? "application/json" : "application/octet-stream";
        }
        map.put("Content-Type", str);
        if (uuid2.equals(uuid)) {
            map.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.zDWsfFRp) {
            map.putAll(this.zDWsfFRp);
        }
        return eLbhX59K(this.eszJ2B0a, strAXYSYCVY, mY3jR.eszJ2B0a(), map);
    }

    public void ivfTYNl(String str, String str2) {
        t3jmd7k.MY3jR.ivfTYNl(str);
        t3jmd7k.MY3jR.ivfTYNl(str2);
        synchronized (this.zDWsfFRp) {
            this.zDWsfFRp.put(str, str2);
        }
    }
}
