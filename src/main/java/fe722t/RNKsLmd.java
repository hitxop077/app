package fe722t;

import android.content.Context;
import app.metrics.analytics.HandshakeConstants;
import app.metrics.analytics.NativeCrypto;
import java.security.MessageDigest;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RNKsLmd implements AAnYcst {
    public static volatile RNKsLmd qLLw0g;
    public static final SFMiYa zPJpxWz = new SFMiYa();
    public final Context aXYSYCVY;
    public volatile String dUI84;
    public final String eLbhX59K;
    public volatile String ivfTYNl;
    public volatile boolean oZ7qYn;
    public volatile String osx7Pl0E;
    public final p349lb.MY3jR rjljd6i;
    public volatile String zDWsfFRp;

    public RNKsLmd(Context context, String str) {
        this.aXYSYCVY = context;
        this.eLbhX59K = str;
        FgkUs1.eszJ2B0a.eszJ2B0a();
        this.rjljd6i = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object dUI84(RNKsLmd rNKsLmd, ContinuationImpl continuationImpl) {
        AfGFIA afGFIA;
        rNKsLmd.getClass();
        if (continuationImpl instanceof AfGFIA) {
            afGFIA = (AfGFIA) continuationImpl;
            int i10 = afGFIA.IIllllIO;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                afGFIA.IIllllIO = i10 - Integer.MIN_VALUE;
            } else {
                afGFIA = new AfGFIA(rNKsLmd, continuationImpl);
            }
        } else {
            afGFIA = new AfGFIA(rNKsLmd, continuationImpl);
        }
        Object objZPJpxWz = afGFIA.O010OlO1O1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = afGFIA.IIllllIO;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objZPJpxWz);
            String str = rNKsLmd.dUI84;
            if (str != null) {
                return str;
            }
            JyjRhy jyjRhy = JyjRhy.eszJ2B0a;
            Context context = rNKsLmd.aXYSYCVY;
            String str2 = (String) NativeCrypto.oqgjooY.getValue();
            afGFIA.OI0Ol00lIIll = rNKsLmd;
            afGFIA.IIllllIO = 1;
            objZPJpxWz = jyjRhy.zPJpxWz(context, str2, afGFIA);
            if (objZPJpxWz == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rNKsLmd = afGFIA.OI0Ol00lIIll;
            ResultKt.throwOnFailure(objZPJpxWz);
        }
        String str3 = (String) objZPJpxWz;
        if (str3 == null) {
            return null;
        }
        rNKsLmd.dUI84 = str3;
        return str3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object oZ7qYn(RNKsLmd rNKsLmd, ContinuationImpl continuationImpl) {
        WEiZIW wEiZIW;
        rNKsLmd.getClass();
        if (continuationImpl instanceof WEiZIW) {
            wEiZIW = (WEiZIW) continuationImpl;
            int i10 = wEiZIW.IIllllIO;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                wEiZIW.IIllllIO = i10 - Integer.MIN_VALUE;
            } else {
                wEiZIW = new WEiZIW(rNKsLmd, continuationImpl);
            }
        } else {
            wEiZIW = new WEiZIW(rNKsLmd, continuationImpl);
        }
        Object objZPJpxWz = wEiZIW.O010OlO1O1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = wEiZIW.IIllllIO;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objZPJpxWz);
            String str = rNKsLmd.osx7Pl0E;
            if (str != null) {
                return str;
            }
            JyjRhy jyjRhy = JyjRhy.eszJ2B0a;
            Context context = rNKsLmd.aXYSYCVY;
            String str2 = (String) NativeCrypto.akPTh9t.getValue();
            wEiZIW.OI0Ol00lIIll = rNKsLmd;
            wEiZIW.IIllllIO = 1;
            objZPJpxWz = jyjRhy.zPJpxWz(context, str2, wEiZIW);
            if (objZPJpxWz == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rNKsLmd = wEiZIW.OI0Ol00lIIll;
            ResultKt.throwOnFailure(objZPJpxWz);
        }
        String str3 = (String) objZPJpxWz;
        if (str3 == null) {
            return null;
        }
        rNKsLmd.osx7Pl0E = str3;
        return str3;
    }

    public static final String q1ORKN(RNKsLmd rNKsLmd, String str) {
        rNKsLmd.getClass();
        byte[] bArrDigest = MessageDigest.getInstance((String) NativeCrypto.rjljd6i.getValue()).digest(str.getBytes(Charsets.UTF_8));
        StringBuilder sb2 = new StringBuilder(bArrDigest.length * 2);
        for (byte b10 : bArrDigest) {
            int i10 = b10 & UByte.MAX_VALUE;
            if (i10 < 16) {
                sb2.append('0');
            }
            sb2.append(Integer.toHexString(i10));
        }
        return sb2.toString();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00af A[Catch: all -> 0x005c, Exception -> 0x006a, TRY_LEAVE, TryCatch #3 {Exception -> 0x006a, blocks: (B:29:0x0066, B:43:0x00ab, B:45:0x00af, B:47:0x00b9), top: B:81:0x0066 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v3, types: [lb.MY3jR] */
    /* JADX WARN: Type inference failed for: r1v5, types: [lb.MY3jR] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [lb.MY3jR] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v23, types: [lb.MY3jR] */
    /* JADX WARN: Type inference failed for: r4v24, types: [lb.MY3jR] */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [lb.MY3jR] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [lb.MY3jR] */
    /* JADX WARN: Type inference failed for: r7v1 */
    public static final Object qLLw0g(RNKsLmd rNKsLmd, Function2 function2, ContinuationImpl continuationImpl) throws Throwable {
        QwG7ExJ qwG7ExJ;
        ?? r10;
        Function2 function3;
        RNKsLmd rNKsLmd2;
        Function2 function4;
        RNKsLmd rNKsLmd3;
        RNKsLmd rNKsLmd4;
        KPH7ZX6 kph7zx6;
        Function2 function5;
        KPH7ZX6 kph7zx7;
        Object objSMxPLer;
        ?? r11;
        Function2 function6;
        RNKsLmd rNKsLmd5;
        ?? r12;
        rNKsLmd.getClass();
        if (continuationImpl instanceof QwG7ExJ) {
            qwG7ExJ = (QwG7ExJ) continuationImpl;
            int i10 = qwG7ExJ.l1IIOI011llI;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                qwG7ExJ.l1IIOI011llI = i10 - Integer.MIN_VALUE;
            } else {
                qwG7ExJ = new QwG7ExJ(rNKsLmd, continuationImpl);
            }
        } else {
            qwG7ExJ = new QwG7ExJ(rNKsLmd, continuationImpl);
        }
        Object objELbhX59K = qwG7ExJ.OIII1llI0;
        ?? coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r13 = qwG7ExJ.l1IIOI011llI;
        try {
            try {
                try {
                    try {
                        if (r13 == 0) {
                            ResultKt.throwOnFailure(objELbhX59K);
                            p349lb.MY3jR mY3jR = rNKsLmd.rjljd6i;
                            qwG7ExJ.OI0Ol00lIIll = rNKsLmd;
                            function3 = function2;
                            qwG7ExJ.O010OlO1O1 = function3;
                            qwG7ExJ.IIO011l0l1 = mY3jR;
                            qwG7ExJ.l1IIOI011llI = 1;
                            if (mY3jR.osx7Pl0E(null, qwG7ExJ) != coroutine_suspended) {
                                rNKsLmd2 = rNKsLmd;
                                r10 = mY3jR;
                            }
                            return coroutine_suspended;
                        }
                        if (r13 != 1) {
                            if (r13 != 2) {
                                if (r13 != 3) {
                                    if (r13 != 4) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    kph7zx7 = qwG7ExJ.IIllllIO;
                                    p349lb.MY3jR mY3jR2 = qwG7ExJ.IIO011l0l1;
                                    function6 = qwG7ExJ.O010OlO1O1;
                                    rNKsLmd5 = qwG7ExJ.OI0Ol00lIIll;
                                    try {
                                        ResultKt.throwOnFailure(objELbhX59K);
                                        r11 = mY3jR2;
                                        String str = (String) function6.invoke((String) objELbhX59K, kph7zx7);
                                        String strReplace$default = StringsKt.replace$default(UUID.randomUUID().toString(), (String) NativeCrypto.eImdmIyv.getValue(), "", false, 4, (Object) null);
                                        String str2 = (String) HandshakeConstants.eLbhX59K.getValue();
                                        rNKsLmd5.osx7Pl0E = null;
                                        rNKsLmd5.dUI84 = null;
                                        rNKsLmd5.zDWsfFRp = strReplace$default;
                                        rNKsLmd5.ivfTYNl = str2;
                                        String strAXYSYCVY = ArqY6z.aXYSYCVY(strReplace$default);
                                        String strEszJ2B0a = ArqY6z.eszJ2B0a(str, strReplace$default, str2);
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put((String) NativeCrypto.fk0tr.getValue(), rNKsLmd5.eLbhX59K);
                                        jSONObject.put((String) NativeCrypto.z3luKc.getValue(), strEszJ2B0a);
                                        jSONObject.put((String) NativeCrypto.egsKh.getValue(), strAXYSYCVY);
                                        String string = jSONObject.toString();
                                        r11.dUI84(null);
                                        return string;
                                    } catch (Exception e10) {
                                        e = e10;
                                        rNKsLmd2 = rNKsLmd5;
                                        rNKsLmd2.oZ7qYn = false;
                                        throw e;
                                    }
                                }
                                r13 = qwG7ExJ.IIO011l0l1;
                                function4 = qwG7ExJ.O010OlO1O1;
                                rNKsLmd4 = qwG7ExJ.OI0Ol00lIIll;
                                try {
                                    ResultKt.throwOnFailure(objELbhX59K);
                                    r12 = r13;
                                    KPH7ZX6 kph7zx8 = (KPH7ZX6) objELbhX59K;
                                    function5 = function4;
                                    kph7zx7 = kph7zx8;
                                    r13 = r12;
                                    GMtmhHQ gMtmhHQ = GMtmhHQ.eszJ2B0a;
                                    Context context = rNKsLmd4.aXYSYCVY;
                                    qwG7ExJ.OI0Ol00lIIll = rNKsLmd4;
                                    qwG7ExJ.O010OlO1O1 = function5;
                                    qwG7ExJ.IIO011l0l1 = r13;
                                    qwG7ExJ.IIllllIO = kph7zx7;
                                    qwG7ExJ.l1IIOI011llI = 4;
                                    objSMxPLer = gMtmhHQ.sMxPLer(context, qwG7ExJ);
                                    if (objSMxPLer != coroutine_suspended) {
                                        r11 = r13;
                                        function6 = function5;
                                        objELbhX59K = objSMxPLer;
                                        rNKsLmd5 = rNKsLmd4;
                                        String str3 = (String) function6.invoke((String) objELbhX59K, kph7zx7);
                                        String strReplace$default2 = StringsKt.replace$default(UUID.randomUUID().toString(), (String) NativeCrypto.eImdmIyv.getValue(), "", false, 4, (Object) null);
                                        String str4 = (String) HandshakeConstants.eLbhX59K.getValue();
                                        rNKsLmd5.osx7Pl0E = null;
                                        rNKsLmd5.dUI84 = null;
                                        rNKsLmd5.zDWsfFRp = strReplace$default2;
                                        rNKsLmd5.ivfTYNl = str4;
                                        String strAXYSYCVY2 = ArqY6z.aXYSYCVY(strReplace$default2);
                                        String strEszJ2B0a2 = ArqY6z.eszJ2B0a(str3, strReplace$default2, str4);
                                        JSONObject jSONObject2 = new JSONObject();
                                        jSONObject2.put((String) NativeCrypto.fk0tr.getValue(), rNKsLmd5.eLbhX59K);
                                        jSONObject2.put((String) NativeCrypto.z3luKc.getValue(), strEszJ2B0a2);
                                        jSONObject2.put((String) NativeCrypto.egsKh.getValue(), strAXYSYCVY2);
                                        String string2 = jSONObject2.toString();
                                        r11.dUI84(null);
                                        return string2;
                                    }
                                    return coroutine_suspended;
                                } catch (Exception e11) {
                                    e = e11;
                                    rNKsLmd2 = rNKsLmd4;
                                    rNKsLmd2.oZ7qYn = false;
                                    throw e;
                                }
                            }
                            r13 = qwG7ExJ.IIO011l0l1;
                            function4 = qwG7ExJ.O010OlO1O1;
                            rNKsLmd3 = qwG7ExJ.OI0Ol00lIIll;
                            try {
                                ResultKt.throwOnFailure(objELbhX59K);
                                r13 = r13;
                                kph7zx6 = (KPH7ZX6) objELbhX59K;
                                if (kph7zx6 == null) {
                                    GMtmhHQ gMtmhHQ2 = GMtmhHQ.eszJ2B0a;
                                    Context context2 = rNKsLmd3.aXYSYCVY;
                                    try {
                                        qwG7ExJ.OI0Ol00lIIll = rNKsLmd3;
                                        qwG7ExJ.O010OlO1O1 = function4;
                                        qwG7ExJ.IIO011l0l1 = r13;
                                        qwG7ExJ.l1IIOI011llI = 3;
                                        objELbhX59K = gMtmhHQ2.eLbhX59K(context2, qwG7ExJ);
                                        if (objELbhX59K != coroutine_suspended) {
                                            rNKsLmd4 = rNKsLmd3;
                                            r12 = r13;
                                            KPH7ZX6 kph7zx9 = (KPH7ZX6) objELbhX59K;
                                            function5 = function4;
                                            kph7zx7 = kph7zx9;
                                            r13 = r12;
                                            GMtmhHQ gMtmhHQ3 = GMtmhHQ.eszJ2B0a;
                                            Context context3 = rNKsLmd4.aXYSYCVY;
                                            qwG7ExJ.OI0Ol00lIIll = rNKsLmd4;
                                            qwG7ExJ.O010OlO1O1 = function5;
                                            qwG7ExJ.IIO011l0l1 = r13;
                                            qwG7ExJ.IIllllIO = kph7zx7;
                                            qwG7ExJ.l1IIOI011llI = 4;
                                            objSMxPLer = gMtmhHQ3.sMxPLer(context3, qwG7ExJ);
                                            if (objSMxPLer != coroutine_suspended) {
                                                r11 = r13;
                                                function6 = function5;
                                                objELbhX59K = objSMxPLer;
                                                rNKsLmd5 = rNKsLmd4;
                                                String str5 = (String) function6.invoke((String) objELbhX59K, kph7zx7);
                                                String strReplace$default3 = StringsKt.replace$default(UUID.randomUUID().toString(), (String) NativeCrypto.eImdmIyv.getValue(), "", false, 4, (Object) null);
                                                String str6 = (String) HandshakeConstants.eLbhX59K.getValue();
                                                rNKsLmd5.osx7Pl0E = null;
                                                rNKsLmd5.dUI84 = null;
                                                rNKsLmd5.zDWsfFRp = strReplace$default3;
                                                rNKsLmd5.ivfTYNl = str6;
                                                String strAXYSYCVY3 = ArqY6z.aXYSYCVY(strReplace$default3);
                                                String strEszJ2B0a3 = ArqY6z.eszJ2B0a(str5, strReplace$default3, str6);
                                                JSONObject jSONObject3 = new JSONObject();
                                                jSONObject3.put((String) NativeCrypto.fk0tr.getValue(), rNKsLmd5.eLbhX59K);
                                                jSONObject3.put((String) NativeCrypto.z3luKc.getValue(), strEszJ2B0a3);
                                                jSONObject3.put((String) NativeCrypto.egsKh.getValue(), strAXYSYCVY3);
                                                String string3 = jSONObject3.toString();
                                                r11.dUI84(null);
                                                return string3;
                                            }
                                        }
                                    } catch (Exception e12) {
                                        e = e12;
                                        rNKsLmd2 = rNKsLmd3;
                                        rNKsLmd2.oZ7qYn = false;
                                        throw e;
                                    }
                                } else {
                                    function5 = function4;
                                    kph7zx7 = kph7zx6;
                                    rNKsLmd4 = rNKsLmd3;
                                    r13 = r13;
                                    GMtmhHQ gMtmhHQ4 = GMtmhHQ.eszJ2B0a;
                                    Context context4 = rNKsLmd4.aXYSYCVY;
                                    qwG7ExJ.OI0Ol00lIIll = rNKsLmd4;
                                    qwG7ExJ.O010OlO1O1 = function5;
                                    qwG7ExJ.IIO011l0l1 = r13;
                                    qwG7ExJ.IIllllIO = kph7zx7;
                                    qwG7ExJ.l1IIOI011llI = 4;
                                    objSMxPLer = gMtmhHQ4.sMxPLer(context4, qwG7ExJ);
                                    if (objSMxPLer != coroutine_suspended) {
                                        r11 = r13;
                                        function6 = function5;
                                        objELbhX59K = objSMxPLer;
                                        rNKsLmd5 = rNKsLmd4;
                                        String str7 = (String) function6.invoke((String) objELbhX59K, kph7zx7);
                                        String strReplace$default4 = StringsKt.replace$default(UUID.randomUUID().toString(), (String) NativeCrypto.eImdmIyv.getValue(), "", false, 4, (Object) null);
                                        String str8 = (String) HandshakeConstants.eLbhX59K.getValue();
                                        rNKsLmd5.osx7Pl0E = null;
                                        rNKsLmd5.dUI84 = null;
                                        rNKsLmd5.zDWsfFRp = strReplace$default4;
                                        rNKsLmd5.ivfTYNl = str8;
                                        String strAXYSYCVY4 = ArqY6z.aXYSYCVY(strReplace$default4);
                                        String strEszJ2B0a4 = ArqY6z.eszJ2B0a(str7, strReplace$default4, str8);
                                        JSONObject jSONObject4 = new JSONObject();
                                        jSONObject4.put((String) NativeCrypto.fk0tr.getValue(), rNKsLmd5.eLbhX59K);
                                        jSONObject4.put((String) NativeCrypto.z3luKc.getValue(), strEszJ2B0a4);
                                        jSONObject4.put((String) NativeCrypto.egsKh.getValue(), strAXYSYCVY4);
                                        String string4 = jSONObject4.toString();
                                        r11.dUI84(null);
                                        return string4;
                                    }
                                }
                                return coroutine_suspended;
                            } catch (Exception e13) {
                                e = e13;
                                rNKsLmd4 = rNKsLmd3;
                                rNKsLmd2 = rNKsLmd4;
                                rNKsLmd2.oZ7qYn = false;
                                throw e;
                            }
                        }
                        p349lb.MY3jR mY3jR3 = qwG7ExJ.IIO011l0l1;
                        function3 = qwG7ExJ.O010OlO1O1;
                        rNKsLmd2 = qwG7ExJ.OI0Ol00lIIll;
                        ResultKt.throwOnFailure(objELbhX59K);
                        r10 = mY3jR3;
                        GMtmhHQ gMtmhHQ5 = GMtmhHQ.eszJ2B0a;
                        Context context5 = rNKsLmd2.aXYSYCVY;
                        qwG7ExJ.OI0Ol00lIIll = rNKsLmd2;
                        qwG7ExJ.O010OlO1O1 = function3;
                        qwG7ExJ.IIO011l0l1 = r10;
                        qwG7ExJ.l1IIOI011llI = 2;
                        Object objIvfTYNl = gMtmhHQ5.ivfTYNl(context5, qwG7ExJ);
                        if (objIvfTYNl != coroutine_suspended) {
                            ?? r14 = r10;
                            objELbhX59K = objIvfTYNl;
                            function4 = function3;
                            r13 = r14;
                            rNKsLmd3 = rNKsLmd2;
                            kph7zx6 = (KPH7ZX6) objELbhX59K;
                            if (kph7zx6 == null) {
                                GMtmhHQ gMtmhHQ6 = GMtmhHQ.eszJ2B0a;
                                Context context6 = rNKsLmd3.aXYSYCVY;
                                qwG7ExJ.OI0Ol00lIIll = rNKsLmd3;
                                qwG7ExJ.O010OlO1O1 = function4;
                                qwG7ExJ.IIO011l0l1 = r13;
                                qwG7ExJ.l1IIOI011llI = 3;
                                objELbhX59K = gMtmhHQ6.eLbhX59K(context6, qwG7ExJ);
                                if (objELbhX59K != coroutine_suspended) {
                                    rNKsLmd4 = rNKsLmd3;
                                    r12 = r13;
                                    KPH7ZX6 kph7zx10 = (KPH7ZX6) objELbhX59K;
                                    function5 = function4;
                                    kph7zx7 = kph7zx10;
                                    r13 = r12;
                                    GMtmhHQ gMtmhHQ7 = GMtmhHQ.eszJ2B0a;
                                    Context context7 = rNKsLmd4.aXYSYCVY;
                                    qwG7ExJ.OI0Ol00lIIll = rNKsLmd4;
                                    qwG7ExJ.O010OlO1O1 = function5;
                                    qwG7ExJ.IIO011l0l1 = r13;
                                    qwG7ExJ.IIllllIO = kph7zx7;
                                    qwG7ExJ.l1IIOI011llI = 4;
                                    objSMxPLer = gMtmhHQ7.sMxPLer(context7, qwG7ExJ);
                                    if (objSMxPLer != coroutine_suspended) {
                                        r11 = r13;
                                        function6 = function5;
                                        objELbhX59K = objSMxPLer;
                                        rNKsLmd5 = rNKsLmd4;
                                        String str9 = (String) function6.invoke((String) objELbhX59K, kph7zx7);
                                        String strReplace$default5 = StringsKt.replace$default(UUID.randomUUID().toString(), (String) NativeCrypto.eImdmIyv.getValue(), "", false, 4, (Object) null);
                                        String str10 = (String) HandshakeConstants.eLbhX59K.getValue();
                                        rNKsLmd5.osx7Pl0E = null;
                                        rNKsLmd5.dUI84 = null;
                                        rNKsLmd5.zDWsfFRp = strReplace$default5;
                                        rNKsLmd5.ivfTYNl = str10;
                                        String strAXYSYCVY5 = ArqY6z.aXYSYCVY(strReplace$default5);
                                        String strEszJ2B0a5 = ArqY6z.eszJ2B0a(str9, strReplace$default5, str10);
                                        JSONObject jSONObject5 = new JSONObject();
                                        jSONObject5.put((String) NativeCrypto.fk0tr.getValue(), rNKsLmd5.eLbhX59K);
                                        jSONObject5.put((String) NativeCrypto.z3luKc.getValue(), strEszJ2B0a5);
                                        jSONObject5.put((String) NativeCrypto.egsKh.getValue(), strAXYSYCVY5);
                                        String string5 = jSONObject5.toString();
                                        r11.dUI84(null);
                                        return string5;
                                    }
                                }
                            } else {
                                function5 = function4;
                                kph7zx7 = kph7zx6;
                                rNKsLmd4 = rNKsLmd3;
                                r13 = r13;
                                GMtmhHQ gMtmhHQ8 = GMtmhHQ.eszJ2B0a;
                                Context context8 = rNKsLmd4.aXYSYCVY;
                                qwG7ExJ.OI0Ol00lIIll = rNKsLmd4;
                                qwG7ExJ.O010OlO1O1 = function5;
                                qwG7ExJ.IIO011l0l1 = r13;
                                qwG7ExJ.IIllllIO = kph7zx7;
                                qwG7ExJ.l1IIOI011llI = 4;
                                objSMxPLer = gMtmhHQ8.sMxPLer(context8, qwG7ExJ);
                                if (objSMxPLer != coroutine_suspended) {
                                    r11 = r13;
                                    function6 = function5;
                                    objELbhX59K = objSMxPLer;
                                    rNKsLmd5 = rNKsLmd4;
                                    String str11 = (String) function6.invoke((String) objELbhX59K, kph7zx7);
                                    String strReplace$default6 = StringsKt.replace$default(UUID.randomUUID().toString(), (String) NativeCrypto.eImdmIyv.getValue(), "", false, 4, (Object) null);
                                    String str12 = (String) HandshakeConstants.eLbhX59K.getValue();
                                    rNKsLmd5.osx7Pl0E = null;
                                    rNKsLmd5.dUI84 = null;
                                    rNKsLmd5.zDWsfFRp = strReplace$default6;
                                    rNKsLmd5.ivfTYNl = str12;
                                    String strAXYSYCVY6 = ArqY6z.aXYSYCVY(strReplace$default6);
                                    String strEszJ2B0a6 = ArqY6z.eszJ2B0a(str11, strReplace$default6, str12);
                                    JSONObject jSONObject6 = new JSONObject();
                                    jSONObject6.put((String) NativeCrypto.fk0tr.getValue(), rNKsLmd5.eLbhX59K);
                                    jSONObject6.put((String) NativeCrypto.z3luKc.getValue(), strEszJ2B0a6);
                                    jSONObject6.put((String) NativeCrypto.egsKh.getValue(), strAXYSYCVY6);
                                    String string6 = jSONObject6.toString();
                                    r11.dUI84(null);
                                    return string6;
                                }
                            }
                        }
                        return coroutine_suspended;
                    } catch (Exception e14) {
                        e = e14;
                        rNKsLmd2.oZ7qYn = false;
                        throw e;
                    }
                    rNKsLmd2.oZ7qYn = true;
                } catch (Throwable th2) {
                    th = th2;
                    r10.dUI84(null);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                coroutine_suspended = r13;
                r10 = coroutine_suspended;
                r10.dUI84(null);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            r10 = coroutine_suspended;
            r10.dUI84(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object zPJpxWz(RNKsLmd rNKsLmd, ContinuationImpl continuationImpl) {
        Gyx10a gyx10a;
        rNKsLmd.getClass();
        if (continuationImpl instanceof Gyx10a) {
            gyx10a = (Gyx10a) continuationImpl;
            int i10 = gyx10a.IIllllIO;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gyx10a.IIllllIO = i10 - Integer.MIN_VALUE;
            } else {
                gyx10a = new Gyx10a(rNKsLmd, continuationImpl);
            }
        } else {
            gyx10a = new Gyx10a(rNKsLmd, continuationImpl);
        }
        Object obj = gyx10a.O010OlO1O1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = gyx10a.IIllllIO;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            JyjRhy jyjRhy = JyjRhy.eszJ2B0a;
            Context context = rNKsLmd.aXYSYCVY;
            gyx10a.OI0Ol00lIIll = rNKsLmd;
            gyx10a.IIllllIO = 1;
            Object objZDWsfFRp = jyjRhy.zDWsfFRp(context, CollectionsKt.listOf((Object[]) new String[]{(String) NativeCrypto.akPTh9t.getValue(), (String) NativeCrypto.oqgjooY.getValue(), (String) NativeCrypto.htsFy.getValue()}), gyx10a);
            if (objZDWsfFRp != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objZDWsfFRp = Unit.INSTANCE;
            }
            if (objZDWsfFRp == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rNKsLmd = gyx10a.OI0Ol00lIIll;
            ResultKt.throwOnFailure(obj);
        }
        rNKsLmd.osx7Pl0E = null;
        rNKsLmd.dUI84 = null;
        return Unit.INSTANCE;
    }

    @Override // fe722t.AAnYcst
    public final Object aXYSYCVY(String str, String str2, String str3, String str4, String str5, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new LV4CzgpJ(this, str, str2, str3, str4, str5, null), continuation);
    }

    @Override // fe722t.AAnYcst
    public final Object eLbhX59K(Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new IWF8xU2q(this, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    @Override // fe722t.AAnYcst
    public final Object eszJ2B0a(Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new Wl27nX2(this, null), continuation);
    }

    @Override // fe722t.AAnYcst
    public final Object ivfTYNl(GAJbYy gAJbYy, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new OTtpwH(this, gAJbYy, null), continuation);
    }

    @Override // fe722t.AAnYcst
    public final Object osx7Pl0E(String str, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new U080F(this, str, null), continuation);
    }

    @Override // fe722t.AAnYcst
    public final Object zDWsfFRp(Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new VVpVRy(this, null), continuation);
    }
}
