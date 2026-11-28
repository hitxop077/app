package androidx.compose.ui.contentcapture;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.LongSparseArray;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import androidx.collection.AliKj1I;
import androidx.collection.ItX6BnZf;
import androidx.collection.U080F;
import androidx.collection.VI3TfJlk;
import androidx.compose.ui.node.EY5bX;
import androidx.compose.ui.node.PNhZ1c;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.GAJbYy;
import androidx.compose.ui.platform.LV4CzgpJ;
import androidx.compose.ui.platform.SiyNFU;
import androidx.compose.ui.semantics.Gyx10a;
import androidx.compose.ui.semantics.SFMiYa;
import androidx.compose.ui.text.O0DWnU;
import androidx.compose.ui.text.QLaNltKD;
import androidx.lifecycle.RkdvoZ;
import fxz8mb.Jg4Z0Io9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.LongIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst implements VVpVRy, androidx.lifecycle.N1vNRFSd, View.OnAttachStateChangeListener {
    public long bBHqyf;
    public SiyNFU cOkM2;
    public final androidx.collection.AAnYcst dNE3s;
    public a90ch9.LNd998w gmzPK;
    public final AndroidComposeView njNibPNp;
    public boolean sRtu3PUY;
    public Function0 vo5p9AUA;
    public final ItX6BnZf xINpNt2d;
    public final AliKj1I zYD7SXW6;
    public long fdmP9GD = 100;
    public MY3jR vskcqLTQ = MY3jR.SHOW_ORIGINAL;
    public boolean pz7TsV = true;
    public final kotlinx.coroutines.channels.W7Cnq5 i2VlO = kotlinx.coroutines.channels.JQAVH.aXYSYCVY(1, null, null, 6, null);
    public final Handler zigsCJW = new Handler(Looper.getMainLooper());
    public U080F ca3iT = VI3TfJlk.eszJ2B0a();
    public AliKj1I xnFvJEz = VI3TfJlk.aXYSYCVY();
    public final Runnable ytgMq = new Runnable() { // from class: androidx.compose.ui.contentcapture.MY3jR
        @Override // java.lang.Runnable
        public final void run() {
            AAnYcst.oZ7qYn(this.njNibPNp);
        }
    };

    /* JADX INFO: renamed from: androidx.compose.ui.contentcapture.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0504AAnYcst {
        public static final C0504AAnYcst eszJ2B0a = new C0504AAnYcst();

        public static final void ivfTYNl(AAnYcst aAnYcst, LongSparseArray longSparseArray) {
            eszJ2B0a.aXYSYCVY(aAnYcst, longSparseArray);
        }

        public final void aXYSYCVY(AAnYcst aAnYcst, LongSparseArray longSparseArray) {
            TranslationResponseValue value;
            CharSequence text;
            LV4CzgpJ lV4CzgpJ;
            SFMiYa sFMiYaAXYSYCVY;
            androidx.compose.ui.semantics.MY3jR mY3jR;
            Function1 function1;
            LongIterator longIteratorEszJ2B0a = wodoxfe.RFQ3AA8.eszJ2B0a(longSparseArray);
            while (longIteratorEszJ2B0a.hasNext()) {
                long jNextLong = longIteratorEszJ2B0a.nextLong();
                ViewTranslationResponse viewTranslationResponseEszJ2B0a = HicDZW.eszJ2B0a(longSparseArray.get(jNextLong));
                if (viewTranslationResponseEszJ2B0a != null && (value = viewTranslationResponseEszJ2B0a.getValue("android:text")) != null && (text = value.getText()) != null && (lV4CzgpJ = (LV4CzgpJ) aAnYcst.rjljd6i().eLbhX59K((int) jNextLong)) != null && (sFMiYaAXYSYCVY = lV4CzgpJ.aXYSYCVY()) != null && (mY3jR = (androidx.compose.ui.semantics.MY3jR) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYaAXYSYCVY.sMxPLer(), androidx.compose.ui.semantics.HicDZW.eszJ2B0a.mK94T())) != null && (function1 = (Function1) mY3jR.eszJ2B0a()) != null) {
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0072  */
        public final void eLbhX59K(AAnYcst aAnYcst, long[] jArr, int[] iArr, Consumer<ViewTranslationRequest> consumer) {
            SFMiYa sFMiYaAXYSYCVY;
            String strIvfTYNl;
            for (long j10 : jArr) {
                LV4CzgpJ lV4CzgpJ = (LV4CzgpJ) aAnYcst.rjljd6i().eLbhX59K((int) j10);
                if (lV4CzgpJ != null && (sFMiYaAXYSYCVY = lV4CzgpJ.aXYSYCVY()) != null) {
                    GU39Hcg.eszJ2B0a();
                    ViewTranslationRequest.Builder builderEszJ2B0a = W7Cnq5.eszJ2B0a(aAnYcst.zPJpxWz().getAutofillId(), sFMiYaAXYSYCVY.yxejkub());
                    List list = (List) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYaAXYSYCVY.sMxPLer(), Gyx10a.eszJ2B0a.jdF33N());
                    if (list != null && (strIvfTYNl = bz1me5.MY3jR.ivfTYNl(list, "\n", null, null, 0, null, null, 62, null)) != null) {
                        builderEszJ2B0a.setValue("android:text", TranslationRequestValue.forText(new androidx.compose.ui.text.LNd998w(strIvfTYNl, null, null, 6, null)));
                        consumer.accept(builderEszJ2B0a.build());
                    }
                }
            }
        }

        public final void zDWsfFRp(final AAnYcst aAnYcst, final LongSparseArray<ViewTranslationResponse> longSparseArray) {
            if (Build.VERSION.SDK_INT < 31) {
                return;
            }
            if (Intrinsics.areEqual(Looper.getMainLooper().getThread(), Thread.currentThread())) {
                aXYSYCVY(aAnYcst, longSparseArray);
            } else {
                aAnYcst.zPJpxWz().post(new Runnable() { // from class: androidx.compose.ui.contentcapture.Bv3FS
                    @Override // java.lang.Runnable
                    public final void run() {
                        AAnYcst.C0504AAnYcst.ivfTYNl(aAnYcst, longSparseArray);
                    }
                });
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        SHOW_ORIGINAL,
        SHOW_TRANSLATED
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.aXYSYCVY(this);
        }
    }

    public AAnYcst(AndroidComposeView androidComposeView, Function0 function0) {
        this.njNibPNp = androidComposeView;
        this.vo5p9AUA = function0;
        int i10 = 0;
        int i11 = 1;
        DefaultConstructorMarker defaultConstructorMarker = null;
        this.zYD7SXW6 = new AliKj1I(i10, i11, defaultConstructorMarker);
        this.xINpNt2d = new ItX6BnZf(i10, i11, defaultConstructorMarker);
        this.dNE3s = new androidx.collection.AAnYcst(i10, i11, defaultConstructorMarker);
        this.cOkM2 = new SiyNFU(androidComposeView.getSemanticsOwner().eszJ2B0a(), VI3TfJlk.eszJ2B0a());
    }

    public static final void oZ7qYn(AAnYcst aAnYcst) {
        if (aAnYcst.q1ORKN()) {
            PNhZ1c.aXYSYCVY(aAnYcst.njNibPNp, false, 1, null);
            aAnYcst.c1pvtY(aAnYcst.njNibPNp.getSemanticsOwner().eszJ2B0a(), aAnYcst.cOkM2);
            aAnYcst.bsO5Vo(aAnYcst.njNibPNp.getSemanticsOwner().eszJ2B0a(), aAnYcst.cOkM2);
            aAnYcst.osx7Pl0E(aAnYcst.rjljd6i());
            aAnYcst.wtGiK9b();
            aAnYcst.sRtu3PUY = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0062  */
    /* JADX WARN: Code duplicated, block: B:28:0x0063  */
    /* JADX WARN: Code duplicated, block: B:31:0x006e A[Catch: all -> 0x0035, TryCatch #1 {all -> 0x0035, blocks: (B:13:0x0030, B:25:0x0056, B:29:0x0066, B:31:0x006e, B:33:0x0077, B:34:0x007a, B:36:0x007e, B:37:0x0087, B:20:0x0048), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0077 A[Catch: all -> 0x0035, TryCatch #1 {all -> 0x0035, blocks: (B:13:0x0030, B:25:0x0056, B:29:0x0066, B:31:0x006e, B:33:0x0077, B:34:0x007a, B:36:0x007e, B:37:0x0087, B:20:0x0048), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x007e A[Catch: all -> 0x0035, TryCatch #1 {all -> 0x0035, blocks: (B:13:0x0030, B:25:0x0056, B:29:0x0066, B:31:0x006e, B:33:0x0077, B:34:0x007a, B:36:0x007e, B:37:0x0087, B:20:0x0048), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x009b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0098, code lost:
    
        if (kotlinx.coroutines.VX4rr.aXYSYCVY(r6, r0) == r1) goto L39;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0098 -> B:14:0x0033). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object aXYSYCVY(kotlin.coroutines.Continuation r10) throws java.lang.Throwable {
        /*
            r9 = this;
            boolean r0 = r10 instanceof androidx.compose.ui.contentcapture.AAnYcst.RFQ3AA8
            if (r0 == 0) goto L13
            r0 = r10
            androidx.compose.ui.contentcapture.AAnYcst$RFQ3AA8 r0 = (androidx.compose.ui.contentcapture.AAnYcst.RFQ3AA8) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.ui.contentcapture.AAnYcst$RFQ3AA8 r0 = new androidx.compose.ui.contentcapture.AAnYcst$RFQ3AA8
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4c
            if (r2 == r4) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r2 = r0.L$1
            kotlinx.coroutines.channels.HicDZW r2 = (kotlinx.coroutines.channels.HicDZW) r2
            java.lang.Object r5 = r0.L$0
            androidx.compose.ui.contentcapture.AAnYcst r5 = (androidx.compose.ui.contentcapture.AAnYcst) r5
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L35
        L33:
            r10 = r2
            goto L56
        L35:
            r10 = move-exception
            goto La5
        L38:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L40:
            java.lang.Object r2 = r0.L$1
            kotlinx.coroutines.channels.HicDZW r2 = (kotlinx.coroutines.channels.HicDZW) r2
            java.lang.Object r5 = r0.L$0
            androidx.compose.ui.contentcapture.AAnYcst r5 = (androidx.compose.ui.contentcapture.AAnYcst) r5
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L35
            goto L66
        L4c:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlinx.coroutines.channels.W7Cnq5 r10 = r9.i2VlO     // Catch: java.lang.Throwable -> La3
            kotlinx.coroutines.channels.HicDZW r10 = r10.iterator()     // Catch: java.lang.Throwable -> La3
            r5 = r9
        L56:
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L35
            r0.L$1 = r10     // Catch: java.lang.Throwable -> L35
            r0.label = r4     // Catch: java.lang.Throwable -> L35
            java.lang.Object r2 = r10.eszJ2B0a(r0)     // Catch: java.lang.Throwable -> L35
            if (r2 != r1) goto L63
            goto L9a
        L63:
            r8 = r2
            r2 = r10
            r10 = r8
        L66:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L35
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r10 == 0) goto L9b
            r2.next()     // Catch: java.lang.Throwable -> L35
            boolean r10 = r5.q1ORKN()     // Catch: java.lang.Throwable -> L35
            if (r10 == 0) goto L7a
            r5.uTIfLNK0()     // Catch: java.lang.Throwable -> L35
        L7a:
            boolean r10 = r5.sRtu3PUY     // Catch: java.lang.Throwable -> L35
            if (r10 != 0) goto L87
            r5.sRtu3PUY = r4     // Catch: java.lang.Throwable -> L35
            android.os.Handler r10 = r5.zigsCJW     // Catch: java.lang.Throwable -> L35
            java.lang.Runnable r6 = r5.ytgMq     // Catch: java.lang.Throwable -> L35
            r10.post(r6)     // Catch: java.lang.Throwable -> L35
        L87:
            androidx.collection.AAnYcst r10 = r5.dNE3s     // Catch: java.lang.Throwable -> L35
            r10.clear()     // Catch: java.lang.Throwable -> L35
            long r6 = r5.fdmP9GD     // Catch: java.lang.Throwable -> L35
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L35
            r0.L$1 = r2     // Catch: java.lang.Throwable -> L35
            r0.label = r3     // Catch: java.lang.Throwable -> L35
            java.lang.Object r10 = kotlinx.coroutines.VX4rr.aXYSYCVY(r6, r0)     // Catch: java.lang.Throwable -> L35
            if (r10 != r1) goto L33
        L9a:
            return r1
        L9b:
            androidx.collection.AAnYcst r10 = r5.dNE3s
            r10.clear()
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        La3:
            r10 = move-exception
            r5 = r9
        La5:
            androidx.collection.AAnYcst r0 = r5.dNE3s
            r0.clear()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.contentcapture.AAnYcst.aXYSYCVY(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x007f A[LOOP:1: B:13:0x0040->B:25:0x007f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x0082 A[EDGE_INSN: B:44:0x0082->B:26:0x0082 BREAK  A[LOOP:1: B:13:0x0040->B:25:0x007f], SYNTHETIC] */
    public final void bsO5Vo(SFMiYa sFMiYa, SiyNFU siyNFU) {
        List listOyaOvpOs = sFMiYa.oyaOvpOs();
        int size = listOyaOvpOs.size();
        for (int i10 = 0; i10 < size; i10++) {
            SFMiYa sFMiYa2 = (SFMiYa) listOyaOvpOs.get(i10);
            if (rjljd6i().eszJ2B0a(sFMiYa2.yxejkub()) && !siyNFU.eszJ2B0a().eszJ2B0a(sFMiYa2.yxejkub())) {
                eTQUrp(sFMiYa2);
            }
        }
        AliKj1I aliKj1I = this.xnFvJEz;
        int[] iArr = aliKj1I.aXYSYCVY;
        long[] jArr = aliKj1I.eszJ2B0a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i11 = 0;
            while (true) {
                long j10 = jArr[i11];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i11 != length) {
                        break;
                        break;
                    }
                    i11++;
                } else {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j10) < 128) {
                            int i14 = iArr[(i11 << 3) + i13];
                            if (!rjljd6i().eszJ2B0a(i14)) {
                                zDWsfFRp(i14);
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i12 != 8) {
                        break;
                    } else if (i11 != length) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
        }
        List listOyaOvpOs2 = sFMiYa.oyaOvpOs();
        int size2 = listOyaOvpOs2.size();
        for (int i15 = 0; i15 < size2; i15++) {
            SFMiYa sFMiYa3 = (SFMiYa) listOyaOvpOs2.get(i15);
            if (rjljd6i().eszJ2B0a(sFMiYa3.yxejkub()) && this.xnFvJEz.eszJ2B0a(sFMiYa3.yxejkub())) {
                Object objELbhX59K = this.xnFvJEz.eLbhX59K(sFMiYa3.yxejkub());
                if (objELbhX59K == null) {
                    hery3p.MY3jR.eLbhX59K("node not present in pruned tree before this change");
                    throw new KotlinNothingValueException();
                }
                bsO5Vo(sFMiYa3, (SiyNFU) objELbhX59K);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0097 A[LOOP:1: B:15:0x0057->B:28:0x0097, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x009a A[EDGE_INSN: B:46:0x009a->B:29:0x009a BREAK  A[LOOP:1: B:15:0x0057->B:28:0x0097], SYNTHETIC] */
    public final void c1pvtY(SFMiYa sFMiYa, SiyNFU siyNFU) {
        int i10 = 0;
        ItX6BnZf itX6BnZf = new ItX6BnZf(i10, 1, null);
        List listOyaOvpOs = sFMiYa.oyaOvpOs();
        int size = listOyaOvpOs.size();
        for (int i11 = 0; i11 < size; i11++) {
            SFMiYa sFMiYa2 = (SFMiYa) listOyaOvpOs.get(i11);
            if (rjljd6i().eszJ2B0a(sFMiYa2.yxejkub())) {
                if (!siyNFU.eszJ2B0a().eszJ2B0a(sFMiYa2.yxejkub())) {
                    uYRSwDm(sFMiYa.rJCQt16());
                    return;
                }
                itX6BnZf.osx7Pl0E(sFMiYa2.yxejkub());
            }
        }
        ItX6BnZf itX6BnZfEszJ2B0a = siyNFU.eszJ2B0a();
        int[] iArr = itX6BnZfEszJ2B0a.aXYSYCVY;
        long[] jArr = itX6BnZfEszJ2B0a.eszJ2B0a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i12 = 0;
            while (true) {
                long j10 = jArr[i12];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i12 != length) {
                        break;
                        break;
                    }
                    i12++;
                } else {
                    int i13 = 8 - ((~(i12 - length)) >>> 31);
                    for (int i14 = 0; i14 < i13; i14++) {
                        if ((255 & j10) < 128 && !itX6BnZf.eszJ2B0a(iArr[(i12 << 3) + i14])) {
                            uYRSwDm(sFMiYa.rJCQt16());
                            return;
                        }
                        j10 >>= 8;
                    }
                    if (i13 != 8) {
                        break;
                    } else if (i12 != length) {
                        break;
                    } else {
                        i12++;
                    }
                }
            }
        }
        List listOyaOvpOs2 = sFMiYa.oyaOvpOs();
        int size2 = listOyaOvpOs2.size();
        while (i10 < size2) {
            SFMiYa sFMiYa3 = (SFMiYa) listOyaOvpOs2.get(i10);
            if (rjljd6i().eszJ2B0a(sFMiYa3.yxejkub())) {
                Object objELbhX59K = this.xnFvJEz.eLbhX59K(sFMiYa3.yxejkub());
                if (objELbhX59K == null) {
                    hery3p.MY3jR.eLbhX59K("node not present in pruned tree before this change");
                    throw new KotlinNothingValueException();
                }
                c1pvtY(sFMiYa3, (SiyNFU) objELbhX59K);
            }
            i10++;
        }
    }

    public final void dUI84() {
        androidx.compose.ui.semantics.MY3jR mY3jR;
        Function0 function0;
        U080F u080fRjljd6i = rjljd6i();
        Object[] objArr = u080fRjljd6i.eLbhX59K;
        long[] jArr = u080fRjljd6i.eszJ2B0a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        androidx.compose.ui.semantics.JQAVH jqavhSMxPLer = ((LV4CzgpJ) objArr[(i10 << 3) + i12]).aXYSYCVY().sMxPLer();
                        if (androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(jqavhSMxPLer, Gyx10a.eszJ2B0a.jAM6dcNA()) != null && (mY3jR = (androidx.compose.ui.semantics.MY3jR) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(jqavhSMxPLer, androidx.compose.ui.semantics.HicDZW.eszJ2B0a.eszJ2B0a())) != null && (function0 = (Function0) mY3jR.eszJ2B0a()) != null) {
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final void eImdmIyv() {
        androidx.compose.ui.semantics.MY3jR mY3jR;
        Function1 function1;
        U080F u080fRjljd6i = rjljd6i();
        Object[] objArr = u080fRjljd6i.eLbhX59K;
        long[] jArr = u080fRjljd6i.eszJ2B0a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        androidx.compose.ui.semantics.JQAVH jqavhSMxPLer = ((LV4CzgpJ) objArr[(i10 << 3) + i12]).aXYSYCVY().sMxPLer();
                        if (Intrinsics.areEqual(androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(jqavhSMxPLer, Gyx10a.eszJ2B0a.jAM6dcNA()), Boolean.FALSE) && (mY3jR = (androidx.compose.ui.semantics.MY3jR) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(jqavhSMxPLer, androidx.compose.ui.semantics.HicDZW.eszJ2B0a.eTQUrp())) != null && (function1 = (Function1) mY3jR.eszJ2B0a()) != null) {
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final void eLbhX59K(int i10, a90ch9.XbU7b xbU7b) {
        if (xbU7b == null) {
            return;
        }
        if (this.xINpNt2d.eszJ2B0a(i10)) {
            this.xINpNt2d.rJCQt16(i10);
        } else {
            this.zYD7SXW6.oyaOvpOs(i10, xbU7b);
        }
    }

    public final void eTQUrp(SFMiYa sFMiYa) {
        if (q1ORKN()) {
            jdF33N(sFMiYa);
            eLbhX59K(sFMiYa.yxejkub(), mK94T(sFMiYa));
            List listOyaOvpOs = sFMiYa.oyaOvpOs();
            int size = listOyaOvpOs.size();
            for (int i10 = 0; i10 < size; i10++) {
                eTQUrp((SFMiYa) listOyaOvpOs.get(i10));
            }
        }
    }

    public final void jAM6dcNA(EY5bX eY5bX) {
        this.pz7TsV = true;
        if (q1ORKN()) {
            uYRSwDm(eY5bX);
        }
    }

    public final void jdF33N(SFMiYa sFMiYa) {
        androidx.compose.ui.semantics.MY3jR mY3jR;
        Function1 function1;
        Function1 function2;
        androidx.compose.ui.semantics.JQAVH jqavhSMxPLer = sFMiYa.sMxPLer();
        Boolean bool = (Boolean) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(jqavhSMxPLer, Gyx10a.eszJ2B0a.jAM6dcNA());
        if (this.vskcqLTQ == MY3jR.SHOW_ORIGINAL && Intrinsics.areEqual(bool, Boolean.TRUE)) {
            androidx.compose.ui.semantics.MY3jR mY3jR2 = (androidx.compose.ui.semantics.MY3jR) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(jqavhSMxPLer, androidx.compose.ui.semantics.HicDZW.eszJ2B0a.eTQUrp());
            if (mY3jR2 == null || (function2 = (Function1) mY3jR2.eszJ2B0a()) == null) {
                return;
            }
            return;
        }
        if (this.vskcqLTQ != MY3jR.SHOW_TRANSLATED || !Intrinsics.areEqual(bool, Boolean.FALSE) || (mY3jR = (androidx.compose.ui.semantics.MY3jR) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(jqavhSMxPLer, androidx.compose.ui.semantics.HicDZW.eszJ2B0a.eTQUrp())) == null || (function1 = (Function1) mY3jR.eszJ2B0a()) == null) {
            return;
        }
    }

    public final a90ch9.XbU7b mK94T(SFMiYa sFMiYa) {
        a90ch9.AAnYcst aAnYcstEszJ2B0a;
        AutofillId autofillIdEszJ2B0a;
        String strOZ7qYn;
        a90ch9.LNd998w lNd998w = this.gmzPK;
        if (lNd998w == null || Build.VERSION.SDK_INT < 29 || (aAnYcstEszJ2B0a = a90ch9.N1vNRFSd.eszJ2B0a(this.njNibPNp)) == null) {
            return null;
        }
        SFMiYa sFMiYaJAM6dcNA = sFMiYa.jAM6dcNA();
        if (sFMiYaJAM6dcNA != null) {
            autofillIdEszJ2B0a = lNd998w.eszJ2B0a(sFMiYaJAM6dcNA.yxejkub());
            if (autofillIdEszJ2B0a == null) {
                return null;
            }
        } else {
            autofillIdEszJ2B0a = aAnYcstEszJ2B0a.eszJ2B0a();
        }
        a90ch9.XbU7b xbU7bAXYSYCVY = lNd998w.aXYSYCVY(autofillIdEszJ2B0a, sFMiYa.yxejkub());
        if (xbU7bAXYSYCVY == null) {
            return null;
        }
        androidx.compose.ui.semantics.JQAVH jqavhSMxPLer = sFMiYa.sMxPLer();
        Gyx10a gyx10a = Gyx10a.eszJ2B0a;
        if (jqavhSMxPLer.dUI84(gyx10a.sMxPLer())) {
            return null;
        }
        Bundle bundleEszJ2B0a = xbU7bAXYSYCVY.eszJ2B0a();
        if (bundleEszJ2B0a != null) {
            bundleEszJ2B0a.putLong("android.view.contentcapture.EventTimestamp", this.bBHqyf);
        }
        String str = (String) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(jqavhSMxPLer, gyx10a.wtGiK9b());
        if (str != null) {
            xbU7bAXYSYCVY.ivfTYNl(sFMiYa.yxejkub(), null, null, str);
        }
        List list = (List) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(jqavhSMxPLer, gyx10a.jdF33N());
        if (list != null) {
            xbU7bAXYSYCVY.aXYSYCVY("android.widget.TextView");
            xbU7bAXYSYCVY.osx7Pl0E(bz1me5.MY3jR.ivfTYNl(list, "\n", null, null, 0, null, null, 62, null));
        }
        androidx.compose.ui.text.LNd998w lNd998w2 = (androidx.compose.ui.text.LNd998w) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(jqavhSMxPLer, gyx10a.dUI84());
        if (lNd998w2 != null) {
            xbU7bAXYSYCVY.aXYSYCVY("android.widget.EditText");
            xbU7bAXYSYCVY.osx7Pl0E(lNd998w2);
        }
        List list2 = (List) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(jqavhSMxPLer, gyx10a.zDWsfFRp());
        if (list2 != null) {
            xbU7bAXYSYCVY.eLbhX59K(bz1me5.MY3jR.ivfTYNl(list2, "\n", null, null, 0, null, null, 62, null));
        }
        androidx.compose.ui.semantics.W7Cnq5 w7Cnq5 = (androidx.compose.ui.semantics.W7Cnq5) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(jqavhSMxPLer, gyx10a.eImdmIyv());
        if (w7Cnq5 != null && (strOZ7qYn = GAJbYy.oZ7qYn(w7Cnq5.uYRSwDm())) != null) {
            xbU7bAXYSYCVY.aXYSYCVY(strOZ7qYn);
        }
        QLaNltKD qLaNltKDIvfTYNl = GAJbYy.ivfTYNl(jqavhSMxPLer);
        if (qLaNltKDIvfTYNl != null) {
            O0DWnU o0DWnUQ1ORKN = qLaNltKDIvfTYNl.q1ORKN();
            xbU7bAXYSYCVY.dUI84(Jg4Z0Io9.oZ7qYn(o0DWnUQ1ORKN.rjljd6i().uYRSwDm()) * o0DWnUQ1ORKN.aXYSYCVY().getDensity() * o0DWnUQ1ORKN.aXYSYCVY().hdY4U1I(), 0, 0, 0);
        }
        fu36n3.HicDZW hicDZWOZ7qYn = sFMiYa.oZ7qYn();
        xbU7bAXYSYCVY.zDWsfFRp((int) hicDZWOZ7qYn.rjljd6i(), (int) hicDZWOZ7qYn.q1ORKN(), 0, 0, (int) hicDZWOZ7qYn.uYRSwDm(), (int) hicDZWOZ7qYn.oZ7qYn());
        return xbU7bAXYSYCVY;
    }

    public final void mTWLV(long[] jArr, int[] iArr, Consumer consumer) {
        C0504AAnYcst.eszJ2B0a.eLbhX59K(this, jArr, iArr, consumer);
    }

    public final void n84TFkA9(AAnYcst aAnYcst, LongSparseArray longSparseArray) {
        C0504AAnYcst.eszJ2B0a.zDWsfFRp(aAnYcst, longSparseArray);
    }

    public final void nyeBEo(SFMiYa sFMiYa) {
        if (q1ORKN()) {
            zDWsfFRp(sFMiYa.yxejkub());
            List listOyaOvpOs = sFMiYa.oyaOvpOs();
            int size = listOyaOvpOs.size();
            for (int i10 = 0; i10 < size; i10++) {
                nyeBEo((SFMiYa) listOyaOvpOs.get(i10));
            }
        }
    }

    @Override // androidx.lifecycle.N1vNRFSd
    public void onStart(RkdvoZ rkdvoZ) {
        this.gmzPK = (a90ch9.LNd998w) this.vo5p9AUA.invoke();
        eTQUrp(this.njNibPNp.getSemanticsOwner().eszJ2B0a());
        uTIfLNK0();
    }

    @Override // androidx.lifecycle.N1vNRFSd
    public void onStop(RkdvoZ rkdvoZ) {
        nyeBEo(this.njNibPNp.getSemanticsOwner().eszJ2B0a());
        uTIfLNK0();
        this.gmzPK = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.zigsCJW.removeCallbacks(this.ytgMq);
        this.gmzPK = null;
    }

    public final void osx7Pl0E(U080F u080f) {
        int[] iArr = u080f.aXYSYCVY;
        long[] jArr = u080f.eszJ2B0a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8;
                int i12 = 8 - ((~(i10 - length)) >>> 31);
                int i13 = 0;
                while (i13 < i12) {
                    if ((255 & j10) < 128) {
                        int i14 = iArr[(i10 << 3) + i13];
                        SiyNFU siyNFU = (SiyNFU) this.xnFvJEz.eLbhX59K(i14);
                        LV4CzgpJ lV4CzgpJ = (LV4CzgpJ) u080f.eLbhX59K(i14);
                        SFMiYa sFMiYaAXYSYCVY = lV4CzgpJ != null ? lV4CzgpJ.aXYSYCVY() : null;
                        if (sFMiYaAXYSYCVY == null) {
                            hery3p.MY3jR.eLbhX59K("no value for specified key");
                            throw new KotlinNothingValueException();
                        }
                        if (siyNFU == null) {
                            Iterator it2 = sFMiYaAXYSYCVY.sMxPLer().iterator();
                            while (it2.hasNext()) {
                                Object key = ((Map.Entry) it2.next()).getKey();
                                Gyx10a gyx10a = Gyx10a.eszJ2B0a;
                                if (Intrinsics.areEqual(key, gyx10a.jdF33N())) {
                                    List list = (List) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYaAXYSYCVY.sMxPLer(), gyx10a.jdF33N());
                                    sMxPLer(sFMiYaAXYSYCVY.yxejkub(), String.valueOf(list != null ? (androidx.compose.ui.text.LNd998w) CollectionsKt.firstOrNull(list) : null));
                                }
                            }
                        } else {
                            Iterator it3 = sFMiYaAXYSYCVY.sMxPLer().iterator();
                            while (it3.hasNext()) {
                                androidx.compose.ui.semantics.Jg4Z0Io9 jg4Z0Io9 = (androidx.compose.ui.semantics.Jg4Z0Io9) ((Map.Entry) it3.next()).getKey();
                                Gyx10a gyx10a2 = Gyx10a.eszJ2B0a;
                                if (Intrinsics.areEqual(jg4Z0Io9, gyx10a2.jdF33N())) {
                                    List list2 = (List) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(siyNFU.aXYSYCVY(), gyx10a2.jdF33N());
                                    androidx.compose.ui.text.LNd998w lNd998w = list2 != null ? (androidx.compose.ui.text.LNd998w) CollectionsKt.firstOrNull(list2) : null;
                                    int i15 = i11;
                                    List list3 = (List) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYaAXYSYCVY.sMxPLer(), gyx10a2.jdF33N());
                                    androidx.compose.ui.text.LNd998w lNd998w2 = list3 != null ? (androidx.compose.ui.text.LNd998w) CollectionsKt.firstOrNull(list3) : null;
                                    if (!Intrinsics.areEqual(lNd998w, lNd998w2)) {
                                        sMxPLer(sFMiYaAXYSYCVY.yxejkub(), String.valueOf(lNd998w2));
                                    }
                                    i11 = i15;
                                }
                            }
                        }
                    }
                    int i16 = i11;
                    j10 >>= i16;
                    i13++;
                    i11 = i16;
                }
                if (i12 != i11) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final void oyaOvpOs() {
        this.vskcqLTQ = MY3jR.SHOW_TRANSLATED;
        eImdmIyv();
    }

    public final boolean q1ORKN() {
        return VVpVRy.ivfTYNl.eszJ2B0a() && this.gmzPK != null;
    }

    public final void qLLw0g() {
        androidx.compose.ui.semantics.MY3jR mY3jR;
        Function1 function1;
        U080F u080fRjljd6i = rjljd6i();
        Object[] objArr = u080fRjljd6i.eLbhX59K;
        long[] jArr = u080fRjljd6i.eszJ2B0a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        androidx.compose.ui.semantics.JQAVH jqavhSMxPLer = ((LV4CzgpJ) objArr[(i10 << 3) + i12]).aXYSYCVY().sMxPLer();
                        if (Intrinsics.areEqual(androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(jqavhSMxPLer, Gyx10a.eszJ2B0a.jAM6dcNA()), Boolean.TRUE) && (mY3jR = (androidx.compose.ui.semantics.MY3jR) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(jqavhSMxPLer, androidx.compose.ui.semantics.HicDZW.eszJ2B0a.eTQUrp())) != null && (function1 = (Function1) mY3jR.eszJ2B0a()) != null) {
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final void rJCQt16() {
        this.vskcqLTQ = MY3jR.SHOW_ORIGINAL;
        qLLw0g();
    }

    public final U080F rjljd6i() {
        if (this.pz7TsV) {
            this.pz7TsV = false;
            this.ca3iT = GAJbYy.aXYSYCVY(this.njNibPNp.getSemanticsOwner());
            this.bBHqyf = System.currentTimeMillis();
        }
        return this.ca3iT;
    }

    public final void rtsRj() {
        this.pz7TsV = true;
        if (!q1ORKN() || this.sRtu3PUY) {
            return;
        }
        this.sRtu3PUY = true;
        this.zigsCJW.post(this.ytgMq);
    }

    public final void sMxPLer(int i10, String str) {
        a90ch9.LNd998w lNd998w;
        if (Build.VERSION.SDK_INT >= 29 && (lNd998w = this.gmzPK) != null) {
            AutofillId autofillIdEszJ2B0a = lNd998w.eszJ2B0a(i10);
            if (autofillIdEszJ2B0a != null) {
                lNd998w.eLbhX59K(autofillIdEszJ2B0a, str);
            } else {
                hery3p.MY3jR.eLbhX59K("Invalid content capture ID");
                throw new KotlinNothingValueException();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00f3 A[LOOP:3: B:39:0x00c4->B:49:0x00f3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x00f6 A[EDGE_INSN: B:61:0x00f6->B:50:0x00f6 BREAK  A[LOOP:3: B:39:0x00c4->B:49:0x00f3], SYNTHETIC] */
    public final void uTIfLNK0() {
        char c10;
        long j10;
        long j11;
        a90ch9.LNd998w lNd998w = this.gmzPK;
        if (lNd998w != null && Build.VERSION.SDK_INT >= 29) {
            char c11 = 7;
            if (this.zYD7SXW6.dUI84()) {
                ArrayList arrayList = new ArrayList();
                AliKj1I aliKj1I = this.zYD7SXW6;
                Object[] objArr = aliKj1I.eLbhX59K;
                long[] jArr = aliKj1I.eszJ2B0a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i10 = 0;
                    j10 = 128;
                    while (true) {
                        long j12 = jArr[i10];
                        j11 = 255;
                        if ((((~j12) << c11) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                            int i12 = 0;
                            while (i12 < i11) {
                                if ((j12 & 255) < 128) {
                                    arrayList.add((a90ch9.XbU7b) objArr[(i10 << 3) + i12]);
                                }
                                j12 >>= 8;
                                i12++;
                                c11 = c11;
                            }
                            c10 = c11;
                            if (i11 != 8) {
                                break;
                            }
                        } else {
                            c10 = c11;
                        }
                        if (i10 == length) {
                            break;
                        }
                        i10++;
                        c11 = c10;
                    }
                } else {
                    c10 = 7;
                    j10 = 128;
                    j11 = 255;
                }
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                for (int i13 = 0; i13 < size; i13++) {
                    arrayList2.add(((a90ch9.XbU7b) arrayList.get(i13)).oZ7qYn());
                }
                lNd998w.zDWsfFRp(arrayList2);
                this.zYD7SXW6.rjljd6i();
            } else {
                c10 = 7;
                j10 = 128;
                j11 = 255;
            }
            if (this.xINpNt2d.eLbhX59K()) {
                ArrayList arrayList3 = new ArrayList();
                ItX6BnZf itX6BnZf = this.xINpNt2d;
                int[] iArr = itX6BnZf.aXYSYCVY;
                long[] jArr2 = itX6BnZf.eszJ2B0a;
                int length2 = jArr2.length - 2;
                if (length2 >= 0) {
                    int i14 = 0;
                    while (true) {
                        long j13 = jArr2[i14];
                        if ((((~j13) << c10) & j13 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i14 != length2) {
                                break;
                                break;
                            }
                            i14++;
                        } else {
                            int i15 = 8 - ((~(i14 - length2)) >>> 31);
                            for (int i16 = 0; i16 < i15; i16++) {
                                if ((j13 & j11) < j10) {
                                    arrayList3.add(Integer.valueOf(iArr[(i14 << 3) + i16]));
                                }
                                j13 >>= 8;
                            }
                            if (i15 != 8) {
                                break;
                            } else if (i14 != length2) {
                                break;
                            } else {
                                i14++;
                            }
                        }
                    }
                }
                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                int size2 = arrayList3.size();
                for (int i17 = 0; i17 < size2; i17++) {
                    arrayList4.add(Long.valueOf(((Number) arrayList3.get(i17)).intValue()));
                }
                lNd998w.ivfTYNl(CollectionsKt.toLongArray(arrayList4));
                this.xINpNt2d.oZ7qYn();
            }
        }
    }

    public final void uYRSwDm(EY5bX eY5bX) {
        if (this.dNE3s.add(eY5bX)) {
            this.i2VlO.eLbhX59K(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x005f A[LOOP:0: B:5:0x0017->B:15:0x005f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0062 A[EDGE_INSN: B:19:0x0062->B:16:0x0062 BREAK  A[LOOP:0: B:5:0x0017->B:15:0x005f], SYNTHETIC] */
    public final void wtGiK9b() {
        this.xnFvJEz.rjljd6i();
        U080F u080fRjljd6i = rjljd6i();
        int[] iArr = u080fRjljd6i.aXYSYCVY;
        Object[] objArr = u080fRjljd6i.eLbhX59K;
        long[] jArr = u080fRjljd6i.eszJ2B0a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i10 != length) {
                        break;
                        break;
                    }
                    i10++;
                } else {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            int i13 = (i10 << 3) + i12;
                            this.xnFvJEz.oyaOvpOs(iArr[i13], new SiyNFU(((LV4CzgpJ) objArr[i13]).aXYSYCVY(), rjljd6i()));
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    } else if (i10 != length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        }
        this.cOkM2 = new SiyNFU(this.njNibPNp.getSemanticsOwner().eszJ2B0a(), rjljd6i());
    }

    public final void yxejkub() {
        this.vskcqLTQ = MY3jR.SHOW_ORIGINAL;
        dUI84();
    }

    public final void zDWsfFRp(int i10) {
        if (this.zYD7SXW6.aXYSYCVY(i10)) {
            this.zYD7SXW6.rJCQt16(i10);
        } else {
            this.xINpNt2d.osx7Pl0E(i10);
        }
    }

    public final AndroidComposeView zPJpxWz() {
        return this.njNibPNp;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }
}
