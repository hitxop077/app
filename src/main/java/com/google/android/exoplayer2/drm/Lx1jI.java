package com.google.android.exoplayer2.drm;

import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.media.metrics.LogSessionId;
import android.text.TextUtils;
import com.google.android.exoplayer2.O5Z56VT6;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import t3jmd7k.YcaGN;
import t3jmd7k.ZKBAd;
import w071tq0.CPitRVD;
import zy642j.IMpOqqn;
import zy642j.NUIvmoc;
import zy642j.XR9Xco;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Lx1jI implements JQAVH {
    public static final JQAVH.RFQ3AA8 zDWsfFRp = new JQAVH.RFQ3AA8() { // from class: zy642j.O5Z56VT6
        @Override // com.google.android.exoplayer2.drm.JQAVH.RFQ3AA8
        public final com.google.android.exoplayer2.drm.JQAVH eszJ2B0a(UUID uuid) {
            return com.google.android.exoplayer2.drm.Lx1jI.uYRSwDm(uuid);
        }
    };
    public final MediaDrm aXYSYCVY;
    public int eLbhX59K;
    public final UUID eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static void aXYSYCVY(MediaDrm mediaDrm, byte[] bArr, CPitRVD cPitRVD) {
            LogSessionId logSessionIdEszJ2B0a = cPitRVD.eszJ2B0a();
            if (logSessionIdEszJ2B0a.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            XR9Xco.eszJ2B0a(t3jmd7k.MY3jR.ivfTYNl(mediaDrm.getPlaybackComponent(bArr))).setLogSessionId(logSessionIdEszJ2B0a);
        }

        public static boolean eszJ2B0a(MediaDrm mediaDrm, String str) {
            return mediaDrm.requiresSecureDecoder(str);
        }
    }

    public Lx1jI(UUID uuid) {
        t3jmd7k.MY3jR.ivfTYNl(uuid);
        t3jmd7k.MY3jR.aXYSYCVY(!O5Z56VT6.aXYSYCVY.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.eszJ2B0a = uuid;
        MediaDrm mediaDrm = new MediaDrm(oyaOvpOs(uuid));
        this.aXYSYCVY = mediaDrm;
        this.eLbhX59K = 1;
        if (O5Z56VT6.zDWsfFRp.equals(uuid) && eImdmIyv()) {
            bsO5Vo(mediaDrm);
        }
    }

    public static void bsO5Vo(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    public static DrmInitData.SchemeData c1pvtY(UUID uuid, List list) {
        if (!O5Z56VT6.zDWsfFRp.equals(uuid)) {
            return (DrmInitData.SchemeData) list.get(0);
        }
        if (YcaGN.eszJ2B0a >= 28 && list.size() > 1) {
            DrmInitData.SchemeData schemeData = (DrmInitData.SchemeData) list.get(0);
            int i10 = 0;
            int length = 0;
            while (true) {
                if (i10 >= list.size()) {
                    byte[] bArr = new byte[length];
                    int i11 = 0;
                    for (int i12 = 0; i12 < list.size(); i12++) {
                        byte[] bArr2 = (byte[]) t3jmd7k.MY3jR.ivfTYNl(((DrmInitData.SchemeData) list.get(i12)).xINpNt2d);
                        int length2 = bArr2.length;
                        System.arraycopy(bArr2, 0, bArr, i11, length2);
                        i11 += length2;
                    }
                    return schemeData.eszJ2B0a(bArr);
                }
                DrmInitData.SchemeData schemeData2 = (DrmInitData.SchemeData) list.get(i10);
                byte[] bArr3 = (byte[]) t3jmd7k.MY3jR.ivfTYNl(schemeData2.xINpNt2d);
                if (!YcaGN.eLbhX59K(schemeData2.zYD7SXW6, schemeData.zYD7SXW6) || !YcaGN.eLbhX59K(schemeData2.gmzPK, schemeData.gmzPK) || !twssb0.Bv3FS.eLbhX59K(bArr3)) {
                    break;
                }
                length += bArr3.length;
                i10++;
            }
        }
        for (int i13 = 0; i13 < list.size(); i13++) {
            DrmInitData.SchemeData schemeData3 = (DrmInitData.SchemeData) list.get(i13);
            int iDUI84 = twssb0.Bv3FS.dUI84((byte[]) t3jmd7k.MY3jR.ivfTYNl(schemeData3.xINpNt2d));
            int i14 = YcaGN.eszJ2B0a;
            if ((i14 < 23 && iDUI84 == 0) || (i14 >= 23 && iDUI84 == 1)) {
                return schemeData3;
            }
        }
        return (DrmInitData.SchemeData) list.get(0);
    }

    public static boolean eImdmIyv() {
        return "ASUS_Z00AD".equals(YcaGN.zDWsfFRp);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:27:0x005e A[RETURN] */
    public static byte[] jAM6dcNA(UUID uuid, byte[] bArr) {
        byte[] bArrIvfTYNl;
        UUID uuid2 = O5Z56VT6.ivfTYNl;
        if (uuid2.equals(uuid)) {
            byte[] bArrIvfTYNl2 = twssb0.Bv3FS.ivfTYNl(bArr, uuid);
            if (bArrIvfTYNl2 != null) {
                bArr = bArrIvfTYNl2;
            }
            bArr = twssb0.Bv3FS.eszJ2B0a(uuid2, mTWLV(bArr));
        }
        if (YcaGN.eszJ2B0a < 23 && O5Z56VT6.zDWsfFRp.equals(uuid)) {
            bArrIvfTYNl = twssb0.Bv3FS.ivfTYNl(bArr, uuid);
            if (bArrIvfTYNl != null) {
                return bArrIvfTYNl;
            }
        } else if (uuid2.equals(uuid) && "Amazon".equals(YcaGN.eLbhX59K)) {
            String str = YcaGN.zDWsfFRp;
            if ("AFTB".equals(str) || "AFTS".equals(str) || "AFTM".equals(str) || "AFTT".equals(str)) {
                bArrIvfTYNl = twssb0.Bv3FS.ivfTYNl(bArr, uuid);
                if (bArrIvfTYNl != null) {
                    return bArrIvfTYNl;
                }
            }
        }
        return bArr;
    }

    public static Lx1jI mK94T(UUID uuid) throws IMpOqqn {
        try {
            return new Lx1jI(uuid);
        } catch (UnsupportedSchemeException e10) {
            throw new IMpOqqn(1, e10);
        } catch (Exception e11) {
            throw new IMpOqqn(2, e11);
        }
    }

    public static byte[] mTWLV(byte[] bArr) {
        ZKBAd zKBAd = new ZKBAd(bArr);
        int iRJCQt16 = zKBAd.rJCQt16();
        short sRtsRj = zKBAd.rtsRj();
        short sRtsRj2 = zKBAd.rtsRj();
        if (sRtsRj != 1 || sRtsRj2 != 1) {
            t3jmd7k.O5Z56VT6.osx7Pl0E("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
            return bArr;
        }
        short sRtsRj3 = zKBAd.rtsRj();
        Charset charset = com.google.common.base.N1vNRFSd.ivfTYNl;
        String strNyeBEo = zKBAd.nyeBEo(sRtsRj3, charset);
        if (strNyeBEo.contains("<LA_URL>")) {
            return bArr;
        }
        int iIndexOf = strNyeBEo.indexOf("</DATA>");
        if (iIndexOf == -1) {
            t3jmd7k.O5Z56VT6.rjljd6i("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
        }
        String strSubstring = strNyeBEo.substring(0, iIndexOf);
        String strSubstring2 = strNyeBEo.substring(iIndexOf);
        StringBuilder sb2 = new StringBuilder(String.valueOf(strSubstring).length() + 26 + String.valueOf(strSubstring2).length());
        sb2.append(strSubstring);
        sb2.append("<LA_URL>https://x</LA_URL>");
        sb2.append(strSubstring2);
        String string = sb2.toString();
        int i10 = iRJCQt16 + 52;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i10);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(i10);
        byteBufferAllocate.putShort(sRtsRj);
        byteBufferAllocate.putShort(sRtsRj2);
        byteBufferAllocate.putShort((short) (string.length() * 2));
        byteBufferAllocate.put(string.getBytes(charset));
        return byteBufferAllocate.array();
    }

    public static UUID oyaOvpOs(UUID uuid) {
        return (YcaGN.eszJ2B0a >= 27 || !O5Z56VT6.eLbhX59K.equals(uuid)) ? uuid : O5Z56VT6.aXYSYCVY;
    }

    public static byte[] rJCQt16(UUID uuid, byte[] bArr) {
        return O5Z56VT6.eLbhX59K.equals(uuid) ? zy642j.MY3jR.eszJ2B0a(bArr) : bArr;
    }

    public static String rtsRj(UUID uuid, String str) {
        return (YcaGN.eszJ2B0a < 26 && O5Z56VT6.eLbhX59K.equals(uuid) && ("video/mp4".equals(str) || "audio/mp4".equals(str))) ? "cenc" : str;
    }

    public static /* synthetic */ JQAVH uYRSwDm(UUID uuid) {
        try {
            return mK94T(uuid);
        } catch (IMpOqqn unused) {
            String strValueOf = String.valueOf(uuid);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 53);
            sb2.append("Failed to instantiate a FrameworkMediaDrm for uuid: ");
            sb2.append(strValueOf);
            sb2.append(".");
            t3jmd7k.O5Z56VT6.eLbhX59K("FrameworkMediaDrm", sb2.toString());
            return new GU39Hcg();
        }
    }

    public static /* synthetic */ void yxejkub(Lx1jI lx1jI, JQAVH.AAnYcst aAnYcst, MediaDrm mediaDrm, byte[] bArr, int i10, int i11, byte[] bArr2) {
        lx1jI.getClass();
        aAnYcst.eszJ2B0a(lx1jI, bArr, i10, i11, bArr2);
    }

    @Override // com.google.android.exoplayer2.drm.JQAVH
    public JQAVH.LNd998w aXYSYCVY() {
        MediaDrm.ProvisionRequest provisionRequest = this.aXYSYCVY.getProvisionRequest();
        return new JQAVH.LNd998w(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // com.google.android.exoplayer2.drm.JQAVH
    public byte[] dUI84(byte[] bArr, byte[] bArr2) {
        if (O5Z56VT6.eLbhX59K.equals(this.eszJ2B0a)) {
            bArr2 = zy642j.MY3jR.aXYSYCVY(bArr2);
        }
        return this.aXYSYCVY.provideKeyResponse(bArr, bArr2);
    }

    @Override // com.google.android.exoplayer2.drm.JQAVH
    public byte[] eLbhX59K() {
        return this.aXYSYCVY.openSession();
    }

    @Override // com.google.android.exoplayer2.drm.JQAVH
    public Map eszJ2B0a(byte[] bArr) {
        return this.aXYSYCVY.queryKeyStatus(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.JQAVH
    public void ivfTYNl(final JQAVH.AAnYcst aAnYcst) {
        this.aXYSYCVY.setOnEventListener(aAnYcst == null ? null : new MediaDrm.OnEventListener() { // from class: zy642j.AXWzg4r
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i10, int i11, byte[] bArr2) {
                com.google.android.exoplayer2.drm.Lx1jI.yxejkub(this.eszJ2B0a, aAnYcst, mediaDrm, bArr, i10, i11, bArr2);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.JQAVH
    /* JADX INFO: renamed from: n84TFkA9, reason: merged with bridge method [inline-methods] */
    public NUIvmoc zPJpxWz(byte[] bArr) {
        return new NUIvmoc(oyaOvpOs(this.eszJ2B0a), bArr, YcaGN.eszJ2B0a < 21 && O5Z56VT6.zDWsfFRp.equals(this.eszJ2B0a) && "L3".equals(sMxPLer("securityLevel")));
    }

    @Override // com.google.android.exoplayer2.drm.JQAVH
    public void oZ7qYn(byte[] bArr) throws DeniedByServerException {
        this.aXYSYCVY.provideProvisionResponse(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.JQAVH
    public void osx7Pl0E(byte[] bArr, CPitRVD cPitRVD) {
        if (YcaGN.eszJ2B0a >= 31) {
            MY3jR.aXYSYCVY(this.aXYSYCVY, bArr, cPitRVD);
        }
    }

    @Override // com.google.android.exoplayer2.drm.JQAVH
    public void q1ORKN(byte[] bArr) {
        this.aXYSYCVY.closeSession(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.JQAVH
    public boolean qLLw0g(byte[] bArr, String str) {
        if (YcaGN.eszJ2B0a >= 31) {
            return MY3jR.eszJ2B0a(this.aXYSYCVY, str);
        }
        try {
            MediaCrypto mediaCrypto = new MediaCrypto(this.eszJ2B0a, bArr);
            try {
                return mediaCrypto.requiresSecureDecoderComponent(str);
            } finally {
                mediaCrypto.release();
            }
        } catch (MediaCryptoException unused) {
            return true;
        }
    }

    @Override // com.google.android.exoplayer2.drm.JQAVH
    public synchronized void release() {
        int i10 = this.eLbhX59K - 1;
        this.eLbhX59K = i10;
        if (i10 == 0) {
            this.aXYSYCVY.release();
        }
    }

    @Override // com.google.android.exoplayer2.drm.JQAVH
    public int rjljd6i() {
        return 2;
    }

    public String sMxPLer(String str) {
        return this.aXYSYCVY.getPropertyString(str);
    }

    @Override // com.google.android.exoplayer2.drm.JQAVH
    public JQAVH.MY3jR uTIfLNK0(byte[] bArr, List list, int i10, HashMap map) throws NotProvisionedException {
        DrmInitData.SchemeData schemeDataC1pvtY;
        byte[] bArrJAM6dcNA;
        String strRtsRj;
        if (list != null) {
            schemeDataC1pvtY = c1pvtY(this.eszJ2B0a, list);
            bArrJAM6dcNA = jAM6dcNA(this.eszJ2B0a, (byte[]) t3jmd7k.MY3jR.ivfTYNl(schemeDataC1pvtY.xINpNt2d));
            strRtsRj = rtsRj(this.eszJ2B0a, schemeDataC1pvtY.zYD7SXW6);
        } else {
            schemeDataC1pvtY = null;
            bArrJAM6dcNA = null;
            strRtsRj = null;
        }
        MediaDrm.KeyRequest keyRequest = this.aXYSYCVY.getKeyRequest(bArr, bArrJAM6dcNA, strRtsRj, i10, map);
        byte[] bArrRJCQt16 = rJCQt16(this.eszJ2B0a, keyRequest.getData());
        String defaultUrl = keyRequest.getDefaultUrl();
        if ("https://x".equals(defaultUrl)) {
            defaultUrl = "";
        }
        if (TextUtils.isEmpty(defaultUrl) && schemeDataC1pvtY != null && !TextUtils.isEmpty(schemeDataC1pvtY.gmzPK)) {
            defaultUrl = schemeDataC1pvtY.gmzPK;
        }
        return new JQAVH.MY3jR(bArrRJCQt16, defaultUrl, YcaGN.eszJ2B0a >= 23 ? keyRequest.getRequestType() : Integer.MIN_VALUE);
    }

    @Override // com.google.android.exoplayer2.drm.JQAVH
    public void zDWsfFRp(byte[] bArr, byte[] bArr2) {
        this.aXYSYCVY.restoreKeys(bArr, bArr2);
    }
}
