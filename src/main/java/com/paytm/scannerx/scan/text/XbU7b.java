package com.paytm.scannerx.scan.text;

import a4dh7ol.Lx1jI;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.paytm.sprint.sdk.SprintConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class XbU7b {
    public static volatile K0.RFQ3AA8 q1ORKN;
    public static float qLLw0g;
    public static volatile boolean uTIfLNK0;
    public static volatile SharedPreferences uYRSwDm;
    public static final MY3jR zPJpxWz = new MY3jR(null);
    public final Context aXYSYCVY;
    public long dUI84;
    public /* synthetic */ K0.RFQ3AA8 eLbhX59K;
    public final M6.RFQ3AA8 eszJ2B0a;
    public com.paytm.scannerx.scan.text.AAnYcst ivfTYNl;
    public boolean oZ7qYn;
    public boolean osx7Pl0E;
    public final long rjljd6i;
    public long zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        READY,
        EXPIRED,
        NOT_VERIFIED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<AAnYcst> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objNyeBEo = XbU7b.this.nyeBEo(null, this);
            return objNyeBEo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objNyeBEo : Result.m428boximpl(objNyeBEo);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final float eLbhX59K() {
            return XbU7b.qLLw0g;
        }

        public final K0.RFQ3AA8 ivfTYNl() {
            K0.RFQ3AA8 rfq3aa8EszJ2B0a;
            K0.RFQ3AA8 rfq3aa8 = XbU7b.q1ORKN;
            if (rfq3aa8 != null) {
                return rfq3aa8;
            }
            synchronized (this) {
                rfq3aa8EszJ2B0a = XbU7b.q1ORKN;
                if (rfq3aa8EszJ2B0a == null) {
                    rfq3aa8EszJ2B0a = K0.AAnYcst.eszJ2B0a(M0.MY3jR.zDWsfFRp);
                    XbU7b.q1ORKN = rfq3aa8EszJ2B0a;
                    Intrinsics.checkNotNullExpressionValue(rfq3aa8EszJ2B0a, "also(...)");
                }
            }
            return rfq3aa8EszJ2B0a;
        }

        public final void osx7Pl0E(float f10) {
            XbU7b.qLLw0g = f10;
        }

        public final SharedPreferences zDWsfFRp(Context context) {
            SharedPreferences sharedPreferences;
            SharedPreferences sharedPreferences2 = XbU7b.uYRSwDm;
            if (sharedPreferences2 != null) {
                return sharedPreferences2;
            }
            synchronized (this) {
                sharedPreferences = XbU7b.uYRSwDm;
                if (sharedPreferences == null) {
                    sharedPreferences = context.getSharedPreferences("ml_kit_model_status", 0);
                    XbU7b.uYRSwDm = sharedPreferences;
                }
            }
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "synchronized(...)");
            return sharedPreferences;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[AAnYcst.values().length];
            try {
                iArr[AAnYcst.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AAnYcst.EXPIRED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AAnYcst.NOT_VERIFIED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    public XbU7b(M6.RFQ3AA8 textScannerConfig, Context context) {
        Intrinsics.checkNotNullParameter(textScannerConfig, "textScannerConfig");
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = textScannerConfig;
        this.aXYSYCVY = context;
        this.eLbhX59K = zPJpxWz.ivfTYNl();
        int i10 = RFQ3AA8.eszJ2B0a[uYRSwDm().ordinal()];
        if (i10 == 1) {
            uTIfLNK0 = true;
        } else {
            if (i10 != 2 && i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            uTIfLNK0();
        }
        this.dUI84 = System.currentTimeMillis();
        this.rjljd6i = 20000L;
    }

    public static final CharSequence bsO5Vo(K0.MY3jR.C0102MY3jR c0102MY3jR) {
        String strOsx7Pl0E = c0102MY3jR.osx7Pl0E();
        Intrinsics.checkNotNullExpressionValue(strOsx7Pl0E, "getText(...)");
        return StringsKt.trim((CharSequence) strOsx7Pl0E).toString();
    }

    public static final CharSequence wtGiK9b(K0.MY3jR.C0102MY3jR c0102MY3jR) {
        String strOsx7Pl0E = c0102MY3jR.osx7Pl0E();
        Intrinsics.checkNotNullExpressionValue(strOsx7Pl0E, "getText(...)");
        return StringsKt.trim((CharSequence) strOsx7Pl0E).toString();
    }

    public static final void z3luKc(XbU7b xbU7b) throws InterruptedException {
        int i10 = 0;
        while (!uTIfLNK0 && i10 < 60) {
            Thread.sleep(SprintConfig.DEFAULT_CACHE_TIMEOUT);
            i10++;
            try {
                long jCurrentTimeMillis = (System.currentTimeMillis() - xbU7b.zDWsfFRp) / ((long) 1000);
                if (Q6.LNd998w.dUI84()) {
                    uTIfLNK0 = true;
                    xbU7b.jdF33N(true);
                    break;
                } else {
                    long j10 = jCurrentTimeMillis % ((long) 30);
                    if (jCurrentTimeMillis == 60) {
                        xbU7b.egsKh();
                    }
                }
            } catch (Exception e10) {
                long jCurrentTimeMillis2 = (System.currentTimeMillis() - xbU7b.zDWsfFRp) / ((long) 1000);
                e10.getMessage();
            }
        }
        if (uTIfLNK0) {
            return;
        }
        xbU7b.jdF33N(false);
    }

    public final boolean c1pvtY(String str) {
        boolean z10;
        boolean z11;
        boolean z12;
        String upperCase = StringsKt.trim((CharSequence) str).toString().toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        int i10 = 0;
        while (true) {
            if (i10 >= upperCase.length()) {
                z10 = false;
                break;
            }
            if (Character.isLetter(upperCase.charAt(i10))) {
                z10 = true;
                break;
            }
            i10++;
        }
        int i11 = 0;
        while (true) {
            if (i11 >= upperCase.length()) {
                z11 = false;
                break;
            }
            if (Character.isDigit(upperCase.charAt(i11))) {
                z11 = true;
                break;
            }
            i11++;
        }
        boolean z13 = z10 && z11;
        int length = upperCase.length();
        boolean z14 = 6 <= length && length < 17;
        int i12 = 0;
        while (true) {
            if (i12 >= upperCase.length()) {
                z12 = true;
                break;
            }
            char cCharAt = upperCase.charAt(i12);
            if (!Character.isUpperCase(cCharAt) && !Character.isDigit(cCharAt)) {
                z12 = false;
                break;
            }
            i12++;
        }
        return z13 && z14 && z12 && (new Regex("[0-9]{2,}").containsMatchIn(upperCase) || new Regex("[A-Z]{2,}").containsMatchIn(upperCase) || new Regex(".*[A-Z][0-9].*").matches(upperCase) || new Regex(".*[0-9][A-Z].*").matches(upperCase));
    }

    public final boolean eImdmIyv(String str) {
        return this.eszJ2B0a.eTQUrp(str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:31:0x008a  */
    public final boolean eTQUrp(String str) throws IOException {
        boolean zMatches;
        if (!this.eszJ2B0a.osx7Pl0E()) {
            str = new Regex("\\s").replace(str, "");
        }
        if (str.length() != this.eszJ2B0a.jAM6dcNA() && this.eszJ2B0a.yxejkub()) {
            this.eszJ2B0a.jAM6dcNA();
            return false;
        }
        String strOyaOvpOs = oyaOvpOs();
        switch (strOyaOvpOs.hashCode()) {
            case -1282431251:
                if (strOyaOvpOs.equals("NUMERIC")) {
                    zMatches = new Regex("^[0-9]+$").matches(str);
                    if (!zMatches && this.eszJ2B0a.yxejkub()) {
                        StringBuilder sb2 = new StringBuilder();
                        int length = str.length();
                        for (int i10 = 0; i10 < length; i10++) {
                            char cCharAt = str.charAt(i10);
                            if (!Character.isDigit(cCharAt)) {
                                sb2.append(cCharAt);
                            }
                        }
                        sb2.toString().length();
                    }
                } else {
                    zMatches = true;
                }
                break;
            case -725414195:
                if (strOyaOvpOs.equals("ALPHABETIC")) {
                    zMatches = new Regex("^[A-Za-z]+$").matches(str);
                    if (!zMatches && this.eszJ2B0a.yxejkub()) {
                        StringBuilder sb3 = new StringBuilder();
                        int length2 = str.length();
                        for (int i11 = 0; i11 < length2; i11++) {
                            char cCharAt2 = str.charAt(i11);
                            if (!Character.isLetter(cCharAt2)) {
                                sb3.append(cCharAt2);
                            }
                        }
                        sb3.toString().length();
                    }
                } else {
                    zMatches = true;
                }
                break;
            case -332480039:
                strOyaOvpOs.equals("CUSTOM_REGEX");
                zMatches = true;
                break;
            case 1173269487:
                if (strOyaOvpOs.equals("ALPHANUMERIC")) {
                    zMatches = new Regex("^[A-Za-z0-9]+$").matches(str);
                    if (!zMatches && this.eszJ2B0a.yxejkub()) {
                        StringBuilder sb4 = new StringBuilder();
                        int length3 = str.length();
                        for (int i12 = 0; i12 < length3; i12++) {
                            char cCharAt3 = str.charAt(i12);
                            if (!Character.isLetterOrDigit(cCharAt3)) {
                                sb4.append(cCharAt3);
                            }
                        }
                        sb4.toString().length();
                    }
                } else {
                    zMatches = true;
                }
                break;
            default:
                zMatches = true;
                break;
        }
        if (!zMatches) {
            this.eszJ2B0a.yxejkub();
            return false;
        }
        if (this.eszJ2B0a.oZ7qYn() != null) {
            try {
                if (!new Regex(this.eszJ2B0a.oZ7qYn()).matches(str)) {
                    if (this.eszJ2B0a.yxejkub()) {
                        this.eszJ2B0a.oZ7qYn();
                    }
                    return false;
                }
            } catch (Exception unused) {
            }
        }
        return true;
    }

    public final void egsKh() {
        try {
            Intrinsics.checkNotNullExpressionValue(new A0.AAnYcst.MY3jR().aXYSYCVY().eszJ2B0a(), "build(...)");
            Intrinsics.checkNotNullExpressionValue(A0.LNd998w.eszJ2B0a(), "getInstance(...)");
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void fk0tr() {
        new Thread(new Runnable() { // from class: com.paytm.scannerx.scan.text.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                XbU7b.z3luKc(this.njNibPNp);
            }
        }).start();
    }

    public final boolean gA0EO(String str, float f10, String str2, float f11) {
        if (str2.length() != 0 && f10 <= 0.1f + f11) {
            return str.length() > str2.length() && f10 >= f11 - 0.05f;
        }
        return true;
    }

    public final float jAM6dcNA(K0.MY3jR.AAnYcst aAnYcst) {
        try {
            float fZDWsfFRp = aAnYcst.zDWsfFRp();
            return fZDWsfFRp >= 0.0f ? fZDWsfFRp : qLLw0g(aAnYcst);
        } catch (Exception unused) {
            return qLLw0g(aAnYcst);
        }
    }

    public final void jdF33N(boolean z10) {
        zPJpxWz.zDWsfFRp(this.aXYSYCVY).edit().putBoolean("ocr_model_downloaded", z10).putLong("model_last_verified", System.currentTimeMillis()).apply();
    }

    public final boolean mK94T(I0.MY3jR mY3jR) {
        if (!this.eszJ2B0a.q1ORKN()) {
            return true;
        }
        int iUTIfLNK0 = mY3jR.uTIfLNK0();
        int iRjljd6i = mY3jR.rjljd6i();
        if (iUTIfLNK0 < this.eszJ2B0a.n84TFkA9() || iRjljd6i < this.eszJ2B0a.oyaOvpOs()) {
            if (this.eszJ2B0a.yxejkub()) {
                this.eszJ2B0a.n84TFkA9();
                this.eszJ2B0a.oyaOvpOs();
            }
            return false;
        }
        if (iUTIfLNK0 / (this.eszJ2B0a.jAM6dcNA() * 1.5f) >= this.eszJ2B0a.rtsRj()) {
            this.eszJ2B0a.yxejkub();
            return true;
        }
        if (this.eszJ2B0a.yxejkub()) {
            this.eszJ2B0a.rtsRj();
        }
        return false;
    }

    public final Pair mTWLV(String str, float f10) {
        boolean zC1pvtY = c1pvtY(new Regex("\\s").replace(str, ""));
        float fZPJpxWz = this.eszJ2B0a.zPJpxWz(zC1pvtY);
        boolean z10 = zC1pvtY && this.eszJ2B0a.qLLw0g();
        this.eszJ2B0a.yxejkub();
        return TuplesKt.to(Float.valueOf(fZPJpxWz), Boolean.valueOf(z10));
    }

    public final J6.XbU7b n84TFkA9(K0.MY3jR mY3jR, long j10) {
        String strIvfTYNl;
        com.paytm.scannerx.scan.text.AAnYcst aAnYcst = this.ivfTYNl;
        if (aAnYcst == null) {
            return null;
        }
        aAnYcst.dUI84();
        aAnYcst.q1ORKN();
        aAnYcst.oZ7qYn();
        this.eszJ2B0a.uTIfLNK0();
        this.eszJ2B0a.bsO5Vo();
        ArrayList<Pair> arrayList = new ArrayList();
        Iterator it2 = mY3jR.aXYSYCVY().iterator();
        while (it2.hasNext()) {
            for (K0.MY3jR.AAnYcst aAnYcst2 : ((K0.MY3jR.N1vNRFSd) it2.next()).zDWsfFRp()) {
                String strOsx7Pl0E = aAnYcst2.osx7Pl0E();
                Intrinsics.checkNotNullExpressionValue(strOsx7Pl0E, "getText(...)");
                String string = StringsKt.trim((CharSequence) strOsx7Pl0E).toString();
                if (string.length() > 0) {
                    ArrayList arrayList2 = new ArrayList();
                    for (K0.MY3jR.C0102MY3jR c0102MY3jR : aAnYcst2.ivfTYNl()) {
                        Intrinsics.checkNotNull(c0102MY3jR);
                        float fRJCQt16 = rJCQt16(c0102MY3jR);
                        int length = c0102MY3jR.osx7Pl0E().length();
                        for (int i10 = 0; i10 < length; i10++) {
                            arrayList2.add(Float.valueOf(fRJCQt16));
                        }
                    }
                    if (eTQUrp(string)) {
                        arrayList.add(TuplesKt.to(string, arrayList2));
                    }
                    List listIvfTYNl = aAnYcst2.ivfTYNl();
                    Intrinsics.checkNotNullExpressionValue(listIvfTYNl, "getElements(...)");
                    String strJoinToString$default = CollectionsKt.joinToString$default(listIvfTYNl, "", null, null, 0, null, new Function1() { // from class: com.paytm.scannerx.scan.text.LNd998w
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return XbU7b.bsO5Vo((K0.MY3jR.C0102MY3jR) obj);
                        }
                    }, 30, null);
                    if (!Intrinsics.areEqual(strJoinToString$default, string) && strJoinToString$default.length() > 0 && eTQUrp(strJoinToString$default)) {
                        arrayList.add(TuplesKt.to(strJoinToString$default, arrayList2));
                    }
                }
            }
        }
        for (Pair pair : arrayList) {
            aAnYcst.aXYSYCVY((String) pair.component1(), (List) pair.component2());
        }
        arrayList.size();
        aAnYcst.dUI84();
        aAnYcst.q1ORKN();
        aAnYcst.oZ7qYn();
        if (aAnYcst.q1ORKN() && (strIvfTYNl = aAnYcst.ivfTYNl()) != null && eTQUrp(strIvfTYNl)) {
            int iDUI84 = aAnYcst.dUI84();
            Float fZDWsfFRp = aAnYcst.zDWsfFRp();
            this.dUI84 = System.currentTimeMillis();
            this.oZ7qYn = false;
            List listAXYSYCVY = mY3jR.aXYSYCVY();
            Intrinsics.checkNotNullExpressionValue(listAXYSYCVY, "getTextBlocks(...)");
            K0.MY3jR.N1vNRFSd n1vNRFSd = (K0.MY3jR.N1vNRFSd) CollectionsKt.firstOrNull(listAXYSYCVY);
            return new J6.XbU7b(strIvfTYNl, n1vNRFSd != null ? n1vNRFSd.eszJ2B0a() : null, j10, iDUI84, fZDWsfFRp);
        }
        if (!aAnYcst.oZ7qYn()) {
            return null;
        }
        int iDUI85 = aAnYcst.dUI84();
        Float fZDWsfFRp2 = aAnYcst.zDWsfFRp();
        this.eszJ2B0a.bsO5Vo();
        aAnYcst.qLLw0g();
        this.osx7Pl0E = false;
        return new J6.XbU7b("::SCANNER_ANALYSIS_TIMEOUT::", null, j10, iDUI85, fZDWsfFRp2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object nyeBEo(I0.MY3jR mY3jR, Continuation continuation) {
        LNd998w lNd998w;
        XbU7b xbU7b;
        long j10;
        J6.XbU7b xbU7bN84TFkA9;
        J6.XbU7b xbU7b2;
        List listAXYSYCVY;
        List listAXYSYCVY2;
        boolean z10 = true;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i10 = lNd998w.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lNd998w.label = i10 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(continuation);
            }
        } else {
            lNd998w = new LNd998w(continuation);
        }
        Object objEszJ2B0a = lNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objEszJ2B0a);
                Result.Companion companion = Result.INSTANCE;
                if (uTIfLNK0) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.dUI84;
                    if (jCurrentTimeMillis > this.rjljd6i && !this.oZ7qYn) {
                        long j11 = jCurrentTimeMillis / ((long) 1000);
                        Q6.LNd998w.zPJpxWz(this.aXYSYCVY);
                        this.oZ7qYn = true;
                    }
                    if (mK94T(mY3jR)) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        Task taskBzHsCEa = this.eLbhX59K.bzHsCEa(mY3jR);
                        Intrinsics.checkNotNullExpressionValue(taskBzHsCEa, "process(...)");
                        lNd998w.L$0 = this;
                        lNd998w.J$0 = jCurrentTimeMillis2;
                        lNd998w.label = 1;
                        objEszJ2B0a = p380mb.AAnYcst.eszJ2B0a(taskBzHsCEa, lNd998w);
                        if (objEszJ2B0a == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        xbU7b = this;
                        j10 = jCurrentTimeMillis2;
                    }
                } else {
                    long jCurrentTimeMillis3 = (System.currentTimeMillis() - this.zDWsfFRp) / ((long) 1000);
                }
                xbU7bN84TFkA9 = null;
                return Result.m429constructorimpl(xbU7bN84TFkA9);
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = lNd998w.J$0;
            xbU7b = (XbU7b) lNd998w.L$0;
            ResultKt.throwOnFailure(objEszJ2B0a);
            Pair pair = new Pair((K0.MY3jR) objEszJ2B0a, Boxing.boxLong(System.currentTimeMillis() - j10));
            K0.MY3jR mY3jR2 = (K0.MY3jR) pair.component1();
            long jLongValue = ((Number) pair.component2()).longValue();
            if (mY3jR2 != null) {
                mY3jR2.eszJ2B0a();
            }
            if (mY3jR2 != null) {
                mY3jR2.eszJ2B0a();
            }
            if (mY3jR2 != null && (listAXYSYCVY2 = mY3jR2.aXYSYCVY()) != null) {
                listAXYSYCVY2.size();
            }
            if (mY3jR2 != null && (listAXYSYCVY = mY3jR2.aXYSYCVY()) != null) {
                int i12 = 0;
                for (Object obj : listAXYSYCVY) {
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    K0.MY3jR.N1vNRFSd n1vNRFSd = (K0.MY3jR.N1vNRFSd) obj;
                    n1vNRFSd.ivfTYNl();
                    n1vNRFSd.zDWsfFRp().size();
                    List listZDWsfFRp = n1vNRFSd.zDWsfFRp();
                    Intrinsics.checkNotNullExpressionValue(listZDWsfFRp, "getLines(...)");
                    int i14 = 0;
                    for (Object obj2 : listZDWsfFRp) {
                        int i15 = i14 + 1;
                        if (i14 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        K0.MY3jR.AAnYcst aAnYcst = (K0.MY3jR.AAnYcst) obj2;
                        aAnYcst.osx7Pl0E();
                        aAnYcst.ivfTYNl().size();
                        List listIvfTYNl = aAnYcst.ivfTYNl();
                        Intrinsics.checkNotNullExpressionValue(listIvfTYNl, "getElements(...)");
                        int i16 = 0;
                        for (Object obj3 : listIvfTYNl) {
                            int i17 = i16 + 1;
                            if (i16 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            K0.MY3jR.C0102MY3jR c0102MY3jR = (K0.MY3jR.C0102MY3jR) obj3;
                            c0102MY3jR.osx7Pl0E();
                            c0102MY3jR.zDWsfFRp();
                            i16 = i17;
                        }
                        i14 = i15;
                    }
                    i12 = i13;
                }
                Unit unit = Unit.INSTANCE;
            }
            if (mY3jR2 != null) {
                String strEszJ2B0a = mY3jR2.eszJ2B0a();
                Intrinsics.checkNotNullExpressionValue(strEszJ2B0a, "getText(...)");
                if (strEszJ2B0a.length() > 0) {
                    xbU7b.sMxPLer();
                    if (!xbU7b.osx7Pl0E || xbU7b.ivfTYNl == null) {
                        z10 = false;
                    }
                    mY3jR2.eszJ2B0a();
                    if (z10) {
                        xbU7bN84TFkA9 = xbU7b.n84TFkA9(mY3jR2, jLongValue);
                    } else {
                        mY3jR2.aXYSYCVY().size();
                        mY3jR2.eszJ2B0a();
                        mY3jR2.eszJ2B0a().length();
                        Iterator it2 = mY3jR2.aXYSYCVY().iterator();
                        float f10 = 0.0f;
                        String str = "";
                        Rect rectEszJ2B0a = null;
                        while (true) {
                            if (it2.hasNext()) {
                                K0.MY3jR.N1vNRFSd n1vNRFSd2 = (K0.MY3jR.N1vNRFSd) it2.next();
                                n1vNRFSd2.ivfTYNl();
                                n1vNRFSd2.ivfTYNl().length();
                                Iterator it3 = n1vNRFSd2.zDWsfFRp().iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        K0.MY3jR.AAnYcst aAnYcst2 = (K0.MY3jR.AAnYcst) it3.next();
                                        aAnYcst2.osx7Pl0E();
                                        aAnYcst2.osx7Pl0E().length();
                                        Intrinsics.checkNotNull(aAnYcst2);
                                        float fJAM6dcNA = xbU7b.jAM6dcNA(aAnYcst2);
                                        String strOsx7Pl0E = aAnYcst2.osx7Pl0E();
                                        Intrinsics.checkNotNullExpressionValue(strOsx7Pl0E, "getText(...)");
                                        Pair pairYxejkub = xbU7b.yxejkub(strOsx7Pl0E, fJAM6dcNA);
                                        float fFloatValue = ((Number) pairYxejkub.component1()).floatValue();
                                        ((Boolean) pairYxejkub.component2()).booleanValue();
                                        if (fJAM6dcNA >= fFloatValue) {
                                            String strOsx7Pl0E2 = aAnYcst2.osx7Pl0E();
                                            Intrinsics.checkNotNullExpressionValue(strOsx7Pl0E2, "getText(...)");
                                            String string = StringsKt.trim((CharSequence) strOsx7Pl0E2).toString();
                                            if (xbU7b.eTQUrp(string)) {
                                                if (xbU7b.gA0EO(string, fJAM6dcNA, str, f10)) {
                                                    rectEszJ2B0a = aAnYcst2.eszJ2B0a();
                                                    f10 = fJAM6dcNA;
                                                    str = string;
                                                }
                                                if (xbU7b.eImdmIyv(string)) {
                                                    string.length();
                                                    float fQ1ORKN = xbU7b.q1ORKN(string, aAnYcst2);
                                                    xbU7b.dUI84 = System.currentTimeMillis();
                                                    xbU7b.oZ7qYn = false;
                                                    xbU7b2 = new J6.XbU7b(string, aAnYcst2.eszJ2B0a(), jLongValue, 1, Boxing.boxFloat(fQ1ORKN));
                                                } else {
                                                    Unit unit2 = Unit.INSTANCE;
                                                }
                                            } else {
                                                Boxing.boxInt(Log.d("TextRecognitionScanner", "❌ Line text failed validation: '" + string + "'"));
                                            }
                                            List listIvfTYNl2 = aAnYcst2.ivfTYNl();
                                            Intrinsics.checkNotNullExpressionValue(listIvfTYNl2, "getElements(...)");
                                            String strJoinToString$default = CollectionsKt.joinToString$default(listIvfTYNl2, "", null, null, 0, null, new Function1() { // from class: com.paytm.scannerx.scan.text.RFQ3AA8
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj4) {
                                                    return XbU7b.wtGiK9b((K0.MY3jR.C0102MY3jR) obj4);
                                                }
                                            }, 30, null);
                                            strJoinToString$default.length();
                                            if (strJoinToString$default.length() <= 0 || !xbU7b.eTQUrp(strJoinToString$default)) {
                                                Boxing.boxInt(Log.d("TextRecognitionScanner", "❌ Combined elements text failed validation: '" + strJoinToString$default + "'"));
                                            } else {
                                                if (xbU7b.gA0EO(strJoinToString$default, fJAM6dcNA, str, f10)) {
                                                    rectEszJ2B0a = aAnYcst2.eszJ2B0a();
                                                    str = strJoinToString$default;
                                                } else {
                                                    fJAM6dcNA = f10;
                                                }
                                                if (xbU7b.eImdmIyv(strJoinToString$default)) {
                                                    float fQ1ORKN2 = xbU7b.q1ORKN(strJoinToString$default, aAnYcst2);
                                                    xbU7b.dUI84 = System.currentTimeMillis();
                                                    xbU7b.oZ7qYn = false;
                                                    xbU7b2 = new J6.XbU7b(string, aAnYcst2.eszJ2B0a(), jLongValue, 1, Boxing.boxFloat(fQ1ORKN2));
                                                } else {
                                                    Unit unit3 = Unit.INSTANCE;
                                                    f10 = fJAM6dcNA;
                                                }
                                            }
                                            Iterator it4 = aAnYcst2.ivfTYNl().iterator();
                                            while (true) {
                                                if (it4.hasNext()) {
                                                    K0.MY3jR.C0102MY3jR c0102MY3jR2 = (K0.MY3jR.C0102MY3jR) it4.next();
                                                    String strOsx7Pl0E3 = c0102MY3jR2.osx7Pl0E();
                                                    Intrinsics.checkNotNullExpressionValue(strOsx7Pl0E3, "getText(...)");
                                                    String string2 = StringsKt.trim((CharSequence) strOsx7Pl0E3).toString();
                                                    Intrinsics.checkNotNull(c0102MY3jR2);
                                                    float fRJCQt16 = xbU7b.rJCQt16(c0102MY3jR2);
                                                    string2.length();
                                                    Pair pairMTWLV = xbU7b.mTWLV(string2, fRJCQt16);
                                                    Iterator it5 = it4;
                                                    float fFloatValue2 = ((Number) pairMTWLV.component1()).floatValue();
                                                    ((Boolean) pairMTWLV.component2()).booleanValue();
                                                    if (!xbU7b.eTQUrp(string2) || fRJCQt16 < fFloatValue2) {
                                                        Boxing.boxInt(xbU7b.eTQUrp(string2) ? Log.d("TextRecognitionScanner", "Element rejected: confidence " + fRJCQt16 + " < threshold " + fFloatValue2) : Log.d("TextRecognitionScanner", "❌ Element text failed validation: '" + string2 + "'"));
                                                    } else {
                                                        if (xbU7b.gA0EO(string2, fRJCQt16, str, f10)) {
                                                            rectEszJ2B0a = c0102MY3jR2.eszJ2B0a();
                                                            str = string2;
                                                            f10 = fRJCQt16;
                                                        }
                                                        if (xbU7b.eImdmIyv(string2)) {
                                                            float fQ1ORKN3 = xbU7b.q1ORKN(string2, c0102MY3jR2);
                                                            xbU7b.dUI84 = System.currentTimeMillis();
                                                            xbU7b.oZ7qYn = false;
                                                            xbU7b2 = new J6.XbU7b(string2, c0102MY3jR2.eszJ2B0a(), jLongValue, 1, Boxing.boxFloat(fQ1ORKN3));
                                                        } else {
                                                            Unit unit4 = Unit.INSTANCE;
                                                        }
                                                    }
                                                    it4 = it5;
                                                } else {
                                                    it2 = it2;
                                                }
                                            }
                                        }
                                    }
                                }
                            } else if (str.length() <= 0 || f10 < xbU7b.rtsRj()) {
                                xbU7b.rtsRj();
                            } else {
                                str.length();
                                xbU7b.dUI84 = System.currentTimeMillis();
                                xbU7b.oZ7qYn = false;
                                xbU7b2 = new J6.XbU7b(str, rectEszJ2B0a, jLongValue, 1, Boxing.boxFloat(f10));
                            }
                            xbU7bN84TFkA9 = xbU7b2;
                        }
                    }
                    return Result.m429constructorimpl(xbU7bN84TFkA9);
                }
            }
            boolean z11 = xbU7b.osx7Pl0E;
            xbU7bN84TFkA9 = null;
            return Result.m429constructorimpl(xbU7bN84TFkA9);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final String oyaOvpOs() {
        if (Intrinsics.areEqual(this.eszJ2B0a.oZ7qYn(), "^[0-9]+$")) {
            return "NUMERIC";
        }
        if (Intrinsics.areEqual(this.eszJ2B0a.oZ7qYn(), "^[A-Za-z]+$")) {
            return "ALPHABETIC";
        }
        if (this.eszJ2B0a.oZ7qYn() != null) {
            return "CUSTOM_REGEX";
        }
        return this.eszJ2B0a.dUI84() ? "ALPHANUMERIC" : "GENERAL";
    }

    public final float q1ORKN(String str, Object obj) {
        float fFloatValue;
        String strReplace = new Regex("\\s").replace(str, "");
        if (strReplace.length() == 0) {
            return 0.5f;
        }
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        if (obj instanceof K0.MY3jR.AAnYcst) {
            int i11 = 0;
            for (K0.MY3jR.C0102MY3jR c0102MY3jR : ((K0.MY3jR.AAnYcst) obj).ivfTYNl()) {
                Intrinsics.checkNotNull(c0102MY3jR);
                float fRJCQt16 = rJCQt16(c0102MY3jR);
                String strOsx7Pl0E = c0102MY3jR.osx7Pl0E();
                Intrinsics.checkNotNullExpressionValue(strOsx7Pl0E, "getText(...)");
                int length = new Regex("\\s").replace(strOsx7Pl0E, "").length();
                for (int i12 = 0; i12 < length; i12++) {
                    if (i11 < strReplace.length()) {
                        arrayList.add(Float.valueOf(fRJCQt16));
                        strReplace.charAt(i11);
                        i11++;
                    }
                }
            }
        } else if (obj instanceof K0.MY3jR.C0102MY3jR) {
            K0.MY3jR.C0102MY3jR c0102MY3jR2 = (K0.MY3jR.C0102MY3jR) obj;
            float fRJCQt17 = rJCQt16(c0102MY3jR2);
            List listIvfTYNl = c0102MY3jR2.ivfTYNl();
            Intrinsics.checkNotNullExpressionValue(listIvfTYNl, "getSymbols(...)");
            if (listIvfTYNl.isEmpty()) {
                int length2 = strReplace.length();
                while (i10 < length2) {
                    arrayList.add(Float.valueOf(fRJCQt17));
                    strReplace.charAt(i10);
                    i10++;
                }
            } else {
                for (K0.MY3jR.RFQ3AA8 rfq3aa8 : c0102MY3jR2.ivfTYNl()) {
                    try {
                        Float fValueOf = Float.valueOf(rfq3aa8.zDWsfFRp());
                        if (fValueOf.floatValue() < 0.0f) {
                            fValueOf = null;
                        }
                        fFloatValue = fValueOf != null ? fValueOf.floatValue() : fRJCQt17;
                    } catch (Exception unused) {
                    }
                    arrayList.add(Float.valueOf(fFloatValue));
                    rfq3aa8.ivfTYNl();
                }
            }
        } else {
            int length3 = strReplace.length();
            while (i10 < length3) {
                arrayList.add(Float.valueOf(0.5f));
                i10++;
            }
        }
        float fAverageOfFloat = arrayList.isEmpty() ? 0.5f : (float) CollectionsKt.averageOfFloat(arrayList);
        arrayList.size();
        return fAverageOfFloat;
    }

    public final float qLLw0g(K0.MY3jR.AAnYcst aAnYcst) {
        if (aAnYcst.ivfTYNl().isEmpty()) {
            return 0.0f;
        }
        List<K0.MY3jR.C0102MY3jR> listIvfTYNl = aAnYcst.ivfTYNl();
        Intrinsics.checkNotNullExpressionValue(listIvfTYNl, "getElements(...)");
        ArrayList arrayList = new ArrayList();
        for (K0.MY3jR.C0102MY3jR c0102MY3jR : listIvfTYNl) {
            Intrinsics.checkNotNull(c0102MY3jR);
            Float fValueOf = Float.valueOf(rJCQt16(c0102MY3jR));
            if (fValueOf.floatValue() < 0.0f) {
                fValueOf = null;
            }
            if (fValueOf != null) {
                arrayList.add(fValueOf);
            }
        }
        if (arrayList.isEmpty()) {
            return 0.0f;
        }
        List listIvfTYNl2 = aAnYcst.ivfTYNl();
        Intrinsics.checkNotNullExpressionValue(listIvfTYNl2, "getElements(...)");
        Iterator it2 = listIvfTYNl2.iterator();
        int length = 0;
        while (it2.hasNext()) {
            length += ((K0.MY3jR.C0102MY3jR) it2.next()).osx7Pl0E().length();
        }
        List listIvfTYNl3 = aAnYcst.ivfTYNl();
        Intrinsics.checkNotNullExpressionValue(listIvfTYNl3, "getElements(...)");
        List list = listIvfTYNl3;
        Iterator it3 = list.iterator();
        Iterator it4 = arrayList.iterator();
        ArrayList arrayList2 = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(list, 10), CollectionsKt.collectionSizeOrDefault(arrayList, 10)));
        while (it3.hasNext() && it4.hasNext()) {
            arrayList2.add(Float.valueOf(((Number) it4.next()).floatValue() * ((K0.MY3jR.C0102MY3jR) it3.next()).osx7Pl0E().length()));
        }
        float fSumOfFloat = CollectionsKt.sumOfFloat(arrayList2);
        if (length > 0) {
            return fSumOfFloat / length;
        }
        return 0.0f;
    }

    public final float rJCQt16(K0.MY3jR.C0102MY3jR c0102MY3jR) {
        try {
            float fZDWsfFRp = c0102MY3jR.zDWsfFRp();
            if (fZDWsfFRp < 0.0f) {
                return zPJpxWz(c0102MY3jR);
            }
            c0102MY3jR.osx7Pl0E();
            return fZDWsfFRp;
        } catch (Exception unused) {
            c0102MY3jR.osx7Pl0E();
            return zPJpxWz(c0102MY3jR);
        }
    }

    public final float rtsRj() {
        return this.eszJ2B0a.sMxPLer();
    }

    public final void sMxPLer() {
        oyaOvpOs();
        this.eszJ2B0a.dUI84();
        this.eszJ2B0a.oZ7qYn();
        this.eszJ2B0a.jAM6dcNA();
        if (this.ivfTYNl == null) {
            com.paytm.scannerx.scan.text.AAnYcst aAnYcst = new com.paytm.scannerx.scan.text.AAnYcst(this.eszJ2B0a.jAM6dcNA(), this.eszJ2B0a.uTIfLNK0(), this.eszJ2B0a.bsO5Vo(), this.eszJ2B0a.rJCQt16());
            this.ivfTYNl = aAnYcst;
            this.osx7Pl0E = true;
            aAnYcst.uTIfLNK0();
            oyaOvpOs();
            this.eszJ2B0a.jAM6dcNA();
            this.eszJ2B0a.uTIfLNK0();
            this.eszJ2B0a.bsO5Vo();
            this.eszJ2B0a.rJCQt16();
        }
    }

    public final void uTIfLNK0() {
        try {
            this.zDWsfFRp = System.currentTimeMillis();
            if (Q6.LNd998w.dUI84()) {
                uTIfLNK0 = true;
                jdF33N(true);
                return;
            }
            I0.MY3jR mY3jREszJ2B0a = I0.MY3jR.eszJ2B0a(Bitmap.createBitmap(32, 32, Bitmap.Config.ARGB_8888), 0);
            Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a, "fromBitmap(...)");
            try {
                Lx1jI.eszJ2B0a(this.eLbhX59K.bzHsCEa(mY3jREszJ2B0a));
                uTIfLNK0 = true;
                jdF33N(true);
            } catch (Exception e10) {
                e10.getMessage();
                uTIfLNK0 = false;
                jdF33N(false);
                fk0tr();
                Unit unit = Unit.INSTANCE;
            }
        } catch (Exception unused) {
            jdF33N(false);
        }
    }

    public final AAnYcst uYRSwDm() {
        SharedPreferences sharedPreferencesZDWsfFRp = zPJpxWz.zDWsfFRp(this.aXYSYCVY);
        boolean z10 = sharedPreferencesZDWsfFRp.getBoolean("ocr_model_downloaded", false);
        long j10 = sharedPreferencesZDWsfFRp.getLong("model_last_verified", 0L);
        if (z10) {
            return (System.currentTimeMillis() - j10) / ((long) 3600000) < 24 ? AAnYcst.READY : AAnYcst.EXPIRED;
        }
        return AAnYcst.NOT_VERIFIED;
    }

    public final Pair yxejkub(String str, float f10) {
        boolean zC1pvtY = c1pvtY(new Regex("\\s").replace(str, ""));
        float fUYRSwDm = this.eszJ2B0a.uYRSwDm(zC1pvtY);
        boolean z10 = zC1pvtY && this.eszJ2B0a.qLLw0g();
        this.eszJ2B0a.yxejkub();
        return TuplesKt.to(Float.valueOf(fUYRSwDm), Boolean.valueOf(z10));
    }

    public final float zPJpxWz(K0.MY3jR.C0102MY3jR c0102MY3jR) {
        if (c0102MY3jR.ivfTYNl().isEmpty()) {
            return 0.0f;
        }
        List listIvfTYNl = c0102MY3jR.ivfTYNl();
        Intrinsics.checkNotNullExpressionValue(listIvfTYNl, "getSymbols(...)");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = listIvfTYNl.iterator();
        while (it2.hasNext()) {
            Float f10 = null;
            try {
                Float fValueOf = Float.valueOf(((K0.MY3jR.RFQ3AA8) it2.next()).zDWsfFRp());
                if (fValueOf.floatValue() >= 0.0f) {
                    f10 = fValueOf;
                }
            } catch (Exception unused) {
            }
            if (f10 != null) {
                arrayList.add(f10);
            }
        }
        if (arrayList.isEmpty()) {
            c0102MY3jR.osx7Pl0E();
            return 0.5f;
        }
        float fAverageOfFloat = (float) CollectionsKt.averageOfFloat(arrayList);
        arrayList.size();
        return fAverageOfFloat;
    }
}
