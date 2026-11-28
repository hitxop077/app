package com.paytm.integrity.standard;

import Q5.AAnYcst;
import R5.HicDZW;
import R5.MY3jR;
import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class StandardIntegrity {
    public static final Companion eszJ2B0a = new Companion(null);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/integrity/standard/StandardIntegrity$Companion;", "", "<init>", "()V", "getInstance", "Lcom/paytm/integrity/standard/StandardIntegrity;", "context", "Landroid/content/Context;", "android-module-integrity_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final StandardIntegrity getInstance(Context context) {
            HicDZW hicDZW;
            Intrinsics.checkNotNullParameter(context, "context");
            MY3jR mY3jR = HicDZW.uYRSwDm;
            AAnYcst standardIntegrityUtility = AAnYcst.eszJ2B0a;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(standardIntegrityUtility, "standardIntegrityUtility");
            HicDZW hicDZW2 = HicDZW.yxejkub;
            if (hicDZW2 != null) {
                return hicDZW2;
            }
            synchronized (mY3jR) {
                hicDZW = HicDZW.yxejkub;
                if (hicDZW == null) {
                    hicDZW = new HicDZW(context, standardIntegrityUtility);
                    HicDZW.yxejkub = hicDZW;
                }
            }
            return hicDZW;
        }

        private Companion() {
        }
    }

    public static final StandardIntegrity ivfTYNl(Context context) {
        return eszJ2B0a.getInstance(context);
    }

    public abstract void aXYSYCVY(P5.MY3jR mY3jR);

    public abstract boolean dUI84(Exception exc);

    public abstract void eLbhX59K(String str, Set set, Function1 function1, long j10);

    public abstract void eszJ2B0a(Function0 function0);

    public abstract boolean oZ7qYn();

    public abstract void osx7Pl0E(long j10, S5.MY3jR mY3jR);

    public abstract Task rjljd6i(Activity activity, int i10, com.google.android.play.core.integrity.AAnYcst aAnYcst);

    public final void zDWsfFRp(String requestHash, Function1 result, long j10) {
        Intrinsics.checkNotNullParameter(requestHash, "requestHash");
        Intrinsics.checkNotNullParameter(result, "result");
        eLbhX59K(requestHash, new LinkedHashSet(), result, j10);
    }
}
