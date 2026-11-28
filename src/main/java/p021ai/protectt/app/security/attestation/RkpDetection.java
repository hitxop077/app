package p021ai.protectt.app.security.attestation;

import Ac.RFQ3AA8;
import Z9.Ncz6mJ;
import android.os.Build;
import java.security.cert.X509Certificate;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import tf9n8a5.TEyEX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\nH\u0002J\u0019\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0014J\u001e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002J\u0016\u0010\u0019\u001a\u0004\u0018\u00010\n2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\u0010\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u001b\u001a\u00020\nH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"}, d2 = {"Lai/protectt/app/security/attestation/RkpDetection;", "", "()V", "MAX_INTERMEDIATE_LIFETIME_DAYS", "", "MILLIS_PER_DAY", "MIN_CERT_CHAIN_WITH_INTERMEDIATE", "", "MIN_RKP_SDK", "RKP_TAG", "", "WIDEVINE_UUID", "Ljava/util/UUID;", "canPerformRkpCheck", "", "widevineLevel", "check", "", "rule", "Lai/protectt/app/security/shouldnotobfuscated/dto/Rule;", "(Lai/protectt/app/security/shouldnotobfuscated/dto/Rule;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "evaluate", "chain", "", "Ljava/security/cert/X509Certificate;", "getCertBeforeAfter", "label", "widevineSecurityLevel", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RkpDetection {
    public static final RkpDetection INSTANCE = new RkpDetection();
    private static final long MAX_INTERMEDIATE_LIFETIME_DAYS = 1095;
    private static final long MILLIS_PER_DAY = 86400000;
    private static final int MIN_CERT_CHAIN_WITH_INTERMEDIATE = 3;
    private static final int MIN_RKP_SDK = 33;
    public static final String RKP_TAG = "TAG";
    private static final UUID WIDEVINE_UUID;

    /* JADX INFO: renamed from: ai.protectt.app.security.attestation.RkpDetection$check$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "ai.protectt.app.security.attestation.RkpDetection", f = "RkpDetection.kt", i = {0, 0}, l = {53}, m = "check", n = {"this", "rule"}, s = {"L$0", "L$1"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RkpDetection.this.check(null, this);
        }
    }

    static {
        UUID uuidFromString = UUID.fromString("edef8ba9-79d6-4ace-a3c8-27dcd51d21ed");
        Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(...)");
        WIDEVINE_UUID = uuidFromString;
    }

    private RkpDetection() {
    }

    private final boolean canPerformRkpCheck(String widevineLevel) {
        return Build.VERSION.SDK_INT >= 33 && StringsKt.equals(StringsKt.trim((CharSequence) widevineLevel).toString(), "L1", true);
    }

    private final void evaluate(Rule rule, List<? extends X509Certificate> chain) {
        if (chain.isEmpty() || chain.size() < 2) {
            return;
        }
        X509Certificate x509Certificate = chain.get(1);
        long time = (x509Certificate.getNotAfter().getTime() - x509Certificate.getNotBefore().getTime()) / 86400000;
        if (time > MAX_INTERMEDIATE_LIFETIME_DAYS) {
            String certBeforeAfter = getCertBeforeAfter(chain);
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            Ncz6mJ.xAepMXB(rule, "L1|sdk=" + Build.VERSION.SDK_INT + "|itmlf=" + time + "d|expected<=1095d|" + certBeforeAfter);
        }
    }

    private final String label(Rule rule) {
        int ruleid = rule.getRuleid();
        String title = rule.getTitle();
        if (title == null) {
            title = RFQ3AA8.GTM_CONSTANTS_SEPERATER;
        }
        return "rule=" + ruleid + "(" + title + ")";
    }

    /* JADX WARN: Unreachable blocks removed: 8, instructions: 9 */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:29:0x004c
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    private final java.lang.String widevineSecurityLevel() {
        /*
            r4 = this;
            r0 = 28
            android.media.MediaDrm r1 = new android.media.MediaDrm     // Catch: java.lang.Throwable -> L29
            java.util.UUID r2 = p021ai.protectt.app.security.attestation.RkpDetection.WIDEVINE_UUID     // Catch: java.lang.Throwable -> L29
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L29
            java.lang.String r2 = "securityLevel"
            java.lang.String r2 = r1.getPropertyString(r2)     // Catch: java.lang.Throwable -> L2a
            java.lang.String r3 = "getPropertyString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)     // Catch: java.lang.Throwable -> L2a
            java.lang.CharSequence r2 = kotlin.text.StringsKt.trim(r2)     // Catch: java.lang.Throwable -> L2a
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L2a
            int r3 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L3b
            if (r3 < r0) goto L25
            r1.release()     // Catch: java.lang.Throwable -> L3b
            goto L3b
        L25:
            r1.release()     // Catch: java.lang.Throwable -> L3b
            goto L3b
        L29:
            r1 = 0
        L2a:
            java.lang.String r2 = ""
            int r3 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L3b
            if (r3 < r0) goto L36
            if (r1 == 0) goto L3b
            r1.release()     // Catch: java.lang.Throwable -> L3b
            goto L3b
        L36:
            if (r1 == 0) goto L3b
            r1.release()     // Catch: java.lang.Throwable -> L3b
        L3b:
            return r2
        L3c:
            r2 = move-exception
            int r3 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L4c
            if (r3 < r0) goto L47
            if (r1 == 0) goto L4c
            r1.release()     // Catch: java.lang.Throwable -> L4c
            goto L4c
        L47:
            if (r1 == 0) goto L4c
            r1.release()     // Catch: java.lang.Throwable -> L4c
        L4c:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p021ai.protectt.app.security.attestation.RkpDetection.widevineSecurityLevel():java.lang.String");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object check(Rule rule, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Object obj;
        RkpDetection rkpDetection;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj2 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = anonymousClass1.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj2);
                try {
                    if (!canPerformRkpCheck(widevineSecurityLevel())) {
                        return Unit.INSTANCE;
                    }
                    TEyEX tEyEX = TEyEX.eszJ2B0a;
                    String str = "verifyIRMCertChain#" + rule.getRuleid();
                    anonymousClass1.L$0 = this;
                    anonymousClass1.L$1 = rule;
                    anonymousClass1.label = 1;
                    if (tEyEX.aXYSYCVY(str, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    rkpDetection = this;
                } catch (Throwable th2) {
                    obj = th2;
                    rkpDetection = this;
                    LogUtil.error$default(LogUtil.INSTANCE, RKP_TAG, rkpDetection.label(rule) + " skipped - check error: " + obj, null, 4, null);
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                rule = (Rule) anonymousClass1.L$1;
                rkpDetection = (RkpDetection) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(obj2);
                } catch (Throwable th3) {
                    obj = th3;
                    LogUtil.error$default(LogUtil.INSTANCE, RKP_TAG, rkpDetection.label(rule) + " skipped - check error: " + obj, null, 4, null);
                }
            }
            rkpDetection.evaluate(rule, AttestationHelper.INSTANCE.getCertChain());
            return Unit.INSTANCE;
        } catch (CancellationException e10) {
            throw e10;
        }
    }

    public final String getCertBeforeAfter(List<? extends X509Certificate> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (chain.size() >= 3) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
            List listDropLast = CollectionsKt.dropLast(CollectionsKt.drop(chain, 1), 1);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listDropLast, 10));
            int i10 = 0;
            for (Object obj : listDropLast) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                X509Certificate x509Certificate = (X509Certificate) obj;
                arrayList.add(i11 + "-bf|" + simpleDateFormat.format(x509Certificate.getNotBefore()) + "|af|" + simpleDateFormat.format(x509Certificate.getNotAfter()));
                i10 = i11;
            }
            ArrayList arrayList2 = !arrayList.isEmpty() ? arrayList : null;
            if (arrayList2 != null) {
                return CollectionsKt.joinToString$default(arrayList2, ",", "[", "]", 0, null, null, 56, null);
            }
        }
        return null;
    }
}
