package p269io.ktor.http.cio;

import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p269io.ktor.utils.io.IMpOqqn;
import p439oa.JQAVH;
import p439oa.LNd998w;
import p439oa.Lx1jI;
import p439oa.RFQ3AA8;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class N1vNRFSd {
    public static final int aXYSYCVY;
    public static final RFQ3AA8 eLbhX59K;
    public static final Set eszJ2B0a = SetsKt.setOf((Object[]) new Character[]{'/', '?', '#', '@'});

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return N1vNRFSd.dUI84(null, null, null, this);
        }
    }

    static {
        IMpOqqn.MY3jR mY3jR = IMpOqqn.aXYSYCVY;
        aXYSYCVY = IMpOqqn.zPJpxWz(mY3jR.aXYSYCVY(), mY3jR.eLbhX59K());
        eLbhX59K = RFQ3AA8.aXYSYCVY.eLbhX59K(CollectionsKt.listOf((Object[]) new String[]{"HTTP/1.0", "HTTP/1.1"}));
    }

    public static final boolean aXYSYCVY(char c10) {
        return Intrinsics.compare((int) c10, 32) <= 0 || StringsKt.contains$default((CharSequence) "\"(),/:;<=>?@[\\]{}", c10, false, 2, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0067 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    /* JADX WARN: Code duplicated, block: B:25:0x0074 A[Catch: all -> 0x0079, TryCatch #2 {all -> 0x0079, blocks: (B:23:0x006c, B:25:0x0074, B:29:0x007c, B:32:0x0090, B:33:0x00b0, B:34:0x00b7, B:35:0x00b8, B:37:0x00c4), top: B:47:0x006c }] */
    /* JADX WARN: Code duplicated, block: B:29:0x007c A[Catch: all -> 0x0079, TryCatch #2 {all -> 0x0079, blocks: (B:23:0x006c, B:25:0x0074, B:29:0x007c, B:32:0x0090, B:33:0x00b0, B:34:0x00b7, B:35:0x00b8, B:37:0x00c4), top: B:47:0x006c }] */
    /* JADX WARN: Code duplicated, block: B:31:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0090 A[Catch: all -> 0x0079, TryCatch #2 {all -> 0x0079, blocks: (B:23:0x006c, B:25:0x0074, B:29:0x007c, B:32:0x0090, B:33:0x00b0, B:34:0x00b7, B:35:0x00b8, B:37:0x00c4), top: B:47:0x006c }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0068 -> B:47:0x006c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object dUI84(p269io.ktor.utils.io.LNd998w r10, p439oa.LNd998w r11, p439oa.JQAVH r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p269io.ktor.http.cio.N1vNRFSd.dUI84(io.ktor.utils.io.LNd998w, oa.LNd998w, oa.JQAVH, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Void eLbhX59K(CharSequence charSequence, JQAVH jqavh) {
        throw new GU39Hcg("No colon in HTTP header in " + charSequence.subSequence(jqavh.aXYSYCVY(), jqavh.eszJ2B0a()).toString() + " in builder: \n" + ((Object) charSequence));
    }

    public static final Void eszJ2B0a(CharSequence charSequence, char c10) {
        throw new GU39Hcg("Character with code " + (c10 & 255) + " is not allowed in header names, \n" + ((Object) charSequence));
    }

    public static final Void ivfTYNl(LNd998w lNd998w, int i10, int i11, char c10) {
        if (c10 == ':') {
            throw new GU39Hcg("Empty header names are not allowed as per RFC7230.");
        }
        if (i10 == i11) {
            throw new GU39Hcg("Multiline headers via line folding is not supported since it is deprecated as per RFC7230.");
        }
        eszJ2B0a(lNd998w, c10);
        throw new KotlinNothingValueException();
    }

    public static /* synthetic */ Object oZ7qYn(p269io.ktor.utils.io.LNd998w lNd998w, LNd998w lNd998w2, JQAVH jqavh, Continuation continuation, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            jqavh = new JQAVH(0, 0);
        }
        return dUI84(lNd998w, lNd998w2, jqavh, continuation);
    }

    public static final void osx7Pl0E(LNd998w text, JQAVH range) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(range, "range");
        int iAXYSYCVY = range.aXYSYCVY();
        int iEszJ2B0a = range.eszJ2B0a();
        int iEszJ2B0a2 = Lx1jI.eszJ2B0a(text, iAXYSYCVY, iEszJ2B0a);
        if (iEszJ2B0a2 >= iEszJ2B0a) {
            range.zDWsfFRp(iEszJ2B0a);
            return;
        }
        int i10 = iEszJ2B0a2;
        int i11 = i10;
        while (i10 < iEszJ2B0a) {
            char cCharAt = text.charAt(i10);
            if (cCharAt != '\t') {
                if (cCharAt == '\n' || cCharAt == '\r') {
                    eszJ2B0a(text, cCharAt);
                    throw new KotlinNothingValueException();
                }
                if (cCharAt != ' ') {
                    i11 = i10;
                }
            }
            i10++;
        }
        range.zDWsfFRp(iEszJ2B0a2);
        range.eLbhX59K(i11 + 1);
    }

    public static final void rjljd6i(CharSequence charSequence) {
        if (StringsKt.endsWith$default(charSequence, (CharSequence) SFMiYa.COLON, false, 2, (Object) null)) {
            throw new GU39Hcg("Host header with ':' should contains port: " + ((Object) charSequence));
        }
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            char cCharAt = charSequence.charAt(i10);
            Set set = eszJ2B0a;
            if (set.contains(Character.valueOf(cCharAt))) {
                throw new GU39Hcg("Host cannot contain any of the following symbols: " + set);
            }
        }
    }

    public static final int zDWsfFRp(LNd998w text, JQAVH range) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(range, "range");
        int iEszJ2B0a = range.eszJ2B0a();
        for (int iAXYSYCVY = range.aXYSYCVY(); iAXYSYCVY < iEszJ2B0a; iAXYSYCVY++) {
            char cCharAt = text.charAt(iAXYSYCVY);
            if (cCharAt == ':' && iAXYSYCVY != range.aXYSYCVY()) {
                range.zDWsfFRp(iAXYSYCVY + 1);
                return iAXYSYCVY;
            }
            if (aXYSYCVY(cCharAt)) {
                ivfTYNl(text, iAXYSYCVY, range.aXYSYCVY(), cCharAt);
                throw new KotlinNothingValueException();
            }
        }
        eLbhX59K(text, range);
        throw new KotlinNothingValueException();
    }
}
