package zu;

import Z9.KeEzd6Yp;
import com.android.volley.VolleyError;
import java.security.cert.X509Certificate;
import klo.yui.bnm.NativeInteractor;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.HandShakeResponse;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.SslDetails;
import p021ai.protectt.app.security.common.helper.LogUtil;
import tf9n8a5.KPH7ZX6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class Bv3FS extends SuspendLambda implements Function2 {
    public AL02fFI ihueSqAL;
    public final /* synthetic */ AL02fFI jy5Wq;
    public final /* synthetic */ X509Certificate[] qrcgs;
    public final /* synthetic */ Runnable xqdx76rP;
    public int yDLVZ;
    public Runnable zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bv3FS(AL02fFI aL02fFI, Runnable runnable, X509Certificate[] x509CertificateArr, Continuation continuation) {
        super(2, continuation);
        this.jy5Wq = aL02fFI;
        this.xqdx76rP = runnable;
        this.qrcgs = x509CertificateArr;
    }

    public static final void ihueSqAL(AL02fFI aL02fFI, X509Certificate[] x509CertificateArr, HandShakeResponse handShakeResponse) {
        if (handShakeResponse != null && StringsKt.equals$default(handShakeResponse.getStatus(), "S", false, 2, null)) {
            SslDetails sslDtls = handShakeResponse.getSslDtls();
            if (sslDtls != null) {
                String pubKey = sslDtls.getSslpublickey();
                Intrinsics.checkNotNullParameter(pubKey, "pubKey");
                vu.U080F.uTIfLNK0(pubKey, "app_protectt_ssl_pub_key");
                String date = sslDtls.getSslexpirydate();
                Intrinsics.checkNotNullParameter(date, "date");
                vu.U080F.uTIfLNK0(date, "app_protectt_ssl_pub_date");
                boolean z10 = KeEzd6Yp.eszJ2B0a;
                KeEzd6Yp.oZ7qYn = Boolean.valueOf(sslDtls.getSslflag());
                if (x509CertificateArr != null) {
                    CPitRVD.eszJ2B0a.qLLw0g(x509CertificateArr, NativeInteractor.INSTANCE.getSSLKey(), 1);
                }
            }
        } else if (handShakeResponse != null) {
            LogUtil logUtil = LogUtil.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(aL02fFI.aXYSYCVY, "access$getTAG$p(...)");
            Intrinsics.checkNotNull(handShakeResponse.getStatusDescription());
            logUtil.getClass();
        }
        KeEzd6Yp.q1ORKN = true;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Bv3FS(this.jy5Wq, this.xqdx76rP, this.qrcgs, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Bv3FS) create((kotlinx.coroutines.QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x009c A[PHI: r1 r4
  0x009c: PHI (r1v17 java.lang.Runnable) = (r1v3 java.lang.Runnable), (r1v18 java.lang.Runnable) binds: [B:23:0x0098, B:30:0x00b5] A[DONT_GENERATE, DONT_INLINE]
  0x009c: PHI (r4v8 zu.AL02fFI) = (r4v2 zu.AL02fFI), (r4v9 zu.AL02fFI) binds: [B:23:0x0098, B:30:0x00b5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x00aa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00a8 -> B:27:0x00ab). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.yDLVZ
            java.lang.String r2 = "access$getTAG$p(...)"
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 != r3) goto L16
            java.lang.Runnable r1 = r7.zhrt
            zu.AL02fFI r4 = r7.ihueSqAL
            kotlin.ResultKt.throwOnFailure(r8)
            goto Lab
        L16:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1e:
            kotlin.ResultKt.throwOnFailure(r8)
            ai.protectt.app.security.api.shouldnotobfuscated.dto.CommonRequest r8 = new ai.protectt.app.security.api.shouldnotobfuscated.dto.CommonRequest     // Catch: java.lang.Exception -> L34
            r8.<init>()     // Catch: java.lang.Exception -> L34
            ai.protectt.app.security.shouldnotobfuscated.dto.ClientInfo r1 = p021ai.protectt.app.security.main.N5ObrQe.tJtGp6b     // Catch: java.lang.Exception -> L34
            r4 = 0
            if (r1 == 0) goto L36
            int r1 = r1.getChannelId()     // Catch: java.lang.Exception -> L34
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)     // Catch: java.lang.Exception -> L34
            goto L37
        L34:
            r8 = move-exception
            goto L75
        L36:
            r1 = r4
        L37:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Exception -> L34
            int r1 = r1.intValue()     // Catch: java.lang.Exception -> L34
            r8.setChannelId(r1)     // Catch: java.lang.Exception -> L34
            zu.MkXy0K3 r1 = zu.MkXy0K3.eLbhX59K     // Catch: java.lang.Exception -> L34
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Exception -> L34
            ai.protectt.app.security.api.shouldnotobfuscated.dto.DeviceDetails r1 = r1.ivfTYNl()     // Catch: java.lang.Exception -> L34
            r8.setDeviceDetails(r1)     // Catch: java.lang.Exception -> L34
            zu.MkXy0K3 r1 = zu.MkXy0K3.eLbhX59K     // Catch: java.lang.Exception -> L34
            if (r1 == 0) goto L55
            ai.protectt.app.security.api.shouldnotobfuscated.dto.RequestInfo r4 = zu.MkXy0K3.zDWsfFRp()     // Catch: java.lang.Exception -> L34
        L55:
            r8.setRequestInfo(r4)     // Catch: java.lang.Exception -> L34
            ai.protectt.app.security.shouldnotobfuscated.dto.ClientInfo r1 = p021ai.protectt.app.security.main.N5ObrQe.tJtGp6b     // Catch: java.lang.Exception -> L34
            r8.setClientInfoHandshake(r1)     // Catch: java.lang.Exception -> L34
            zu.Jg4Z0Io9 r1 = zu.Jg4Z0Io9.eszJ2B0a     // Catch: java.lang.Exception -> L34
            zu.AL02fFI r1 = r7.jy5Wq     // Catch: java.lang.Exception -> L34
            java.security.cert.X509Certificate[] r4 = r7.qrcgs     // Catch: java.lang.Exception -> L34
            zu.JQAVH r5 = new zu.JQAVH     // Catch: java.lang.Exception -> L34
            r5.<init>()     // Catch: java.lang.Exception -> L34
            zu.AL02fFI r1 = r7.jy5Wq     // Catch: java.lang.Exception -> L34
            java.security.cert.X509Certificate[] r4 = r7.qrcgs     // Catch: java.lang.Exception -> L34
            zu.Lx1jI r6 = new zu.Lx1jI     // Catch: java.lang.Exception -> L34
            r6.<init>()     // Catch: java.lang.Exception -> L34
            zu.Jg4Z0Io9.uTIfLNK0(r8, r5, r6)     // Catch: java.lang.Exception -> L34
            goto L94
        L75:
            Z9.KeEzd6Yp.q1ORKN = r3
            ai.protectt.app.security.common.helper.LogUtil r1 = p021ai.protectt.app.security.common.helper.LogUtil.INSTANCE
            zu.AL02fFI r4 = r7.jy5Wq
            java.lang.String r4 = r4.aXYSYCVY
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "callCustRefId API: Error: ====::: "
            r5.append(r6)
            r5.append(r8)
            java.lang.String r5 = r5.toString()
            r1.error(r4, r5, r8)
        L94:
            java.lang.Runnable r8 = r7.xqdx76rP
            if (r8 == 0) goto Lc4
            zu.AL02fFI r1 = r7.jy5Wq
            r4 = r1
            r1 = r8
        L9c:
            r7.ihueSqAL = r4
            r7.zhrt = r1
            r7.yDLVZ = r3
            r5 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r8 = kotlinx.coroutines.VX4rr.aXYSYCVY(r5, r7)
            if (r8 != r0) goto Lab
            return r0
        Lab:
            int r8 = tf9n8a5.KPH7ZX6.q1ORKN
            r5 = 5
            if (r8 > r5) goto Lc4
            int r8 = r8 + r3
            tf9n8a5.KPH7ZX6.q1ORKN = r8
            boolean r8 = Z9.KeEzd6Yp.q1ORKN
            if (r8 == 0) goto L9c
            ai.protectt.app.security.common.helper.LogUtil r8 = p021ai.protectt.app.security.common.helper.LogUtil.INSTANCE
            java.lang.String r0 = r4.aXYSYCVY
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            r8.getClass()
            r1.run()
        Lc4:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: zu.Bv3FS.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public static final void ihueSqAL(AL02fFI aL02fFI, X509Certificate[] x509CertificateArr, VolleyError volleyError) {
        LogUtil logUtil = LogUtil.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(aL02fFI.aXYSYCVY, "access$getTAG$p(...)");
        if (volleyError != null) {
            volleyError.toString();
        }
        logUtil.getClass();
        int i10 = KPH7ZX6.qLLw0g;
        if (i10 == 0) {
            KPH7ZX6.qLLw0g = i10 + 1;
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new Bv3FS(aL02fFI, null, x509CertificateArr, null), 2, null);
        } else {
            if (x509CertificateArr != null) {
                CPitRVD.eszJ2B0a.qLLw0g(x509CertificateArr, NativeInteractor.INSTANCE.getSSLKey(), 0);
            }
            KeEzd6Yp.q1ORKN = true;
        }
    }
}
