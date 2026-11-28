package com.paytm.android.pd.tomobilenew.repo;

import android.content.Context;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst {
    public final O3.RFQ3AA8 aXYSYCVY;
    public final H3.MY3jR eLbhX59K;
    public final Context eszJ2B0a;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public AAnYcst(Context context, O3.RFQ3AA8 communicator, H3.MY3jR configStore) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        this.eszJ2B0a = context;
        this.aXYSYCVY = communicator;
        this.eLbhX59K = configStore;
    }

    public final void eszJ2B0a(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            Result.Companion companion = Result.INSTANCE;
            if (this.aXYSYCVY.aXYSYCVY("tmSuggestionCache") && this.eLbhX59K.e13FQ6()) {
                O3.RFQ3AA8.MY3jR.aXYSYCVY(this.aXYSYCVY, this.eszJ2B0a, message, "NewToMobile", "pd_he_suggestion_cache", null, 16, null);
                Result.m429constructorimpl(Unit.INSTANCE);
            }
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }
}
