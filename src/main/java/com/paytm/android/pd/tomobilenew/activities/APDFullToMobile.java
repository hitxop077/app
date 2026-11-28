package com.paytm.android.pd.tomobilenew.activities;

import G3.LNd998w;
import G3.MY3jR;
import G3.N1vNRFSd;
import O3.RFQ3AA8;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.activity.NUIvmoc;
import androidx.activity.UjGBKKw;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import androidx.core.view.RNKsLmd;
import com.paytm.android.pd.base.activities.APDBase;
import com.paytm.android.pd.tomobilenew.activities.APDFullToMobile;
import com.paytm.android.pd.tomobilenew.fragments.ECK8f;
import com.paytm.android.pd.tomobilenew.fragments.Wl27nX2;
import com.paytm.android.pd.tomobilenew.usecase.DrXCNOo9;
import com.paytm.android.pd.tomobilenew.viewmodels.XbU7b;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p524r4.GU39Hcg;
import p524r4.Jg4Z0Io9;
import p760z3.Bv3FS;
import p760z3.VI3TfJlk;
import p760z3.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000b\u0010\u0003J\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0013R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010$\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/paytm/android/pd/tomobilenew/activities/APDFullToMobile;", "Lcom/paytm/android/pd/base/activities/APDBase;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "onUserInteraction", "onDestroy", "Lr4/Jg4Z0Io9;", "data", "", "screenOpenElapsedMs", "xINpNt2d", "(Lr4/Jg4Z0Io9;J)V", "fdmP9GD", "(Lr4/Jg4Z0Io9;)V", "ytgMq", "qLTwSRg", "LG3/MY3jR;", "njNibPNp", "LG3/MY3jR;", "vo5p9AUA", "()LG3/MY3jR;", "setAnalytics", "(LG3/MY3jR;)V", "analytics", "LO3/RFQ3AA8;", "LO3/RFQ3AA8;", "gmzPK", "()LO3/RFQ3AA8;", "setCommunicator", "(LO3/RFQ3AA8;)V", "communicator", "Lcom/paytm/android/pd/tomobilenew/fragments/Wl27nX2;", "Lcom/paytm/android/pd/tomobilenew/fragments/Wl27nX2;", "fullToMobileFragment", "Lcom/paytm/android/pd/tomobilenew/fragments/ECK8f;", "zYD7SXW6", "Lcom/paytm/android/pd/tomobilenew/fragments/ECK8f;", "filteredToMobileFragment", "MY3jR", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class APDFullToMobile extends APDBase {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Wl27nX2 fullToMobileFragment;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public MY3jR analytics;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public RFQ3AA8 communicator;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public ECK8f filteredToMobileFragment;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int fdmP9GD = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[GU39Hcg.values().length];
            try {
                iArr[GU39Hcg.RECENTS_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GU39Hcg.CONTACTS_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.activities.APDFullToMobile$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(Context context, Jg4Z0Io9 data) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(data, "data");
            Intent intent = new Intent(context, (Class<?>) APDFullToMobile.class);
            p761z4.MY3jR.eszJ2B0a(intent, context);
            intent.putExtra("data", data);
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    public static final boolean c7YX1WU9(APDFullToMobile aPDFullToMobile, Resources it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return aPDFullToMobile.z4RQA();
    }

    public static final String i2VlO(GU39Hcg gU39Hcg) {
        int i10 = AAnYcst.eszJ2B0a[gU39Hcg.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? p760z3.RFQ3AA8.eszJ2B0a().aXYSYCVY().tV9jQB5() : p760z3.RFQ3AA8.eszJ2B0a().aXYSYCVY().ceTXybVl();
        }
        return p760z3.RFQ3AA8.eszJ2B0a().aXYSYCVY().myMyVU();
    }

    public static final boolean nhkrxQ(APDFullToMobile aPDFullToMobile, Resources it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return aPDFullToMobile.z4RQA();
    }

    public static final int sRtu3PUY(GU39Hcg gU39Hcg) {
        int i10 = AAnYcst.eszJ2B0a[gU39Hcg.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? VI3TfJlk.pd_full_tomobile_title : VI3TfJlk.pd_full_tomobile_contacts_only_title_1;
        }
        return VI3TfJlk.pd_full_tomobile_recents_only_title_1;
    }

    public static final HTDmd unpHX(View view, HTDmd insets) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(insets, "insets");
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), insets.osx7Pl0E(HTDmd.VI3TfJlk.aXYSYCVY() | HTDmd.VI3TfJlk.oZ7qYn()).zDWsfFRp);
        return insets;
    }

    public static final int xnFvJEz(GU39Hcg gU39Hcg) {
        int i10 = AAnYcst.eszJ2B0a[gU39Hcg.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? VI3TfJlk.pd_full_tomobile_subtitle : VI3TfJlk.pd_full_tomobile_contacts_only_subtitle;
        }
        return VI3TfJlk.pd_full_tomobile_recents_only_subtitle;
    }

    public final void fdmP9GD(Jg4Z0Io9 data) {
        ECK8f eCK8fEszJ2B0a = ECK8f.INSTANCE.eszJ2B0a(new ECK8f.AAnYcst(data.getSource(), data.getSourceTracker(), data.getSfUrl(), data.getKeyboardState(), data.getKeyboardType(), data.getFilterType(), sRtu3PUY(data.getFilterType()), xnFvJEz(data.getFilterType()), i2VlO(data.getFilterType()), -1, G3.RFQ3AA8.KEY_TO_MOBILE_SUGGESTION_WITHOUT_TABS.getValue()));
        this.filteredToMobileFragment = eCK8fEszJ2B0a;
        getSupportFragmentManager().rtsRj().n84TFkA9(Bv3FS.fragment_container, eCK8fEszJ2B0a, "filteredToMobile").qLLw0g();
    }

    public final RFQ3AA8 gmzPK() {
        RFQ3AA8 rfq3aa8 = this.communicator;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("communicator");
        return null;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ECK8f eCK8f = this.filteredToMobileFragment;
        if (eCK8f == null || eCK8f.zLvhw()) {
            Wl27nX2 wl27nX2 = this.fullToMobileFragment;
            if (wl27nX2 != null && !wl27nX2.nXpFZpm()) {
                super.onBackPressed();
            }
        } else {
            super.onBackPressed();
        }
        overridePendingTransition(W7Cnq5.mte_do_not_move, W7Cnq5.mte_bottom_down);
    }

    @Override // com.paytm.android.pd.base.activities.APDBase, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        long jZDWsfFRp = DrXCNOo9.zDWsfFRp();
        UjGBKKw.MY3jR mY3jR = UjGBKKw.ivfTYNl;
        NUIvmoc.aXYSYCVY(this, mY3jR.eszJ2B0a(0, 0, new Function1() { // from class: n4.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(APDFullToMobile.nhkrxQ(this.njNibPNp, (Resources) obj));
            }
        }), mY3jR.eszJ2B0a(0, 0, new Function1() { // from class: n4.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(APDFullToMobile.c7YX1WU9(this.njNibPNp, (Resources) obj));
            }
        }));
        super.onCreate(savedInstanceState);
        p760z3.RFQ3AA8.eszJ2B0a().yxejkub(this);
        com.paytm.android.pd.databinding.MY3jR mY3jRELbhX59K = com.paytm.android.pd.databinding.MY3jR.eLbhX59K(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K, "inflate(...)");
        setContentView(mY3jRELbhX59K.getRoot());
        B7egvu.oG3PNj(mY3jRELbhX59K.getRoot(), new RNKsLmd() { // from class: n4.RFQ3AA8
            @Override // androidx.core.view.RNKsLmd
            public final HTDmd onApplyWindowInsets(View view, HTDmd hTDmd) {
                return APDFullToMobile.unpHX(view, hTDmd);
            }
        });
        Serializable serializableExtra = getIntent().getSerializableExtra("data");
        Jg4Z0Io9 jg4Z0Io9 = serializableExtra instanceof Jg4Z0Io9 ? (Jg4Z0Io9) serializableExtra : null;
        if (jg4Z0Io9 == null) {
            throw new IllegalArgumentException("Startup Data is required");
        }
        int i10 = AAnYcst.eszJ2B0a[jg4Z0Io9.getFilterType().ordinal()];
        if (i10 == 1 || i10 == 2) {
            jg4Z0Io9.getFilterType().getValue();
            fdmP9GD(jg4Z0Io9);
            qLTwSRg(jg4Z0Io9);
        } else {
            xINpNt2d(jg4Z0Io9, jZDWsfFRp);
            ytgMq(jg4Z0Io9);
        }
        gmzPK().uYRSwDm("StandaloneToMobile");
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        XbU7b.njNibPNp.eszJ2B0a();
        com.paytm.android.pd.tomobilenew.viewmodels.RFQ3AA8.njNibPNp.eszJ2B0a();
    }

    @Override // android.app.Activity
    public void onUserInteraction() {
        Unit unit;
        super.onUserInteraction();
        try {
            Result.Companion companion = Result.INSTANCE;
            Wl27nX2 wl27nX2 = this.fullToMobileFragment;
            if (wl27nX2 != null) {
                wl27nX2.vpxfL5();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m429constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final void qLTwSRg(Jg4Z0Io9 data) {
        String value;
        int i10 = AAnYcst.eszJ2B0a[data.getFilterType().ordinal()];
        if (i10 != 1) {
            value = i10 != 2 ? "" : LNd998w.TO_MOBILE_REVAMP_SEE_ALL_CONTACT.getValue();
        } else {
            value = LNd998w.TO_MOBILE_REVAMP_SEE_ALL_RECENT.getValue();
        }
        vo5p9AUA().ivfTYNl(new G3.XbU7b(G3.RFQ3AA8.KEY_TO_MOBILE_SUGGESTION_WITHOUT_TABS.getValue(), value, N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), data.getSource(), null, null, null, null, null, null, null, null, 4080, null));
    }

    public final MY3jR vo5p9AUA() {
        MY3jR mY3jR = this.analytics;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analytics");
        return null;
    }

    public final void xINpNt2d(Jg4Z0Io9 data, long screenOpenElapsedMs) {
        Wl27nX2 wl27nX2EszJ2B0a = Wl27nX2.INSTANCE.eszJ2B0a(new Wl27nX2.AAnYcst(data.getSource(), data.getSourceTracker(), data.getSfUrl(), true, data.getKeyboardState(), data.getKeyboardType(), VI3TfJlk.pd_full_tomobile_title, VI3TfJlk.pd_full_tomobile_subtitle, p760z3.RFQ3AA8.eszJ2B0a().aXYSYCVY().tV9jQB5(), -1, G3.RFQ3AA8.KEY_TO_MOBILE_SUGGESTION_WITHOUT_TABS.getValue(), Long.valueOf(screenOpenElapsedMs)));
        this.fullToMobileFragment = wl27nX2EszJ2B0a;
        getSupportFragmentManager().rtsRj().n84TFkA9(Bv3FS.fragment_container, wl27nX2EszJ2B0a, "fullToMobile").qLLw0g();
    }

    public final void ytgMq(Jg4Z0Io9 data) {
        vo5p9AUA().ivfTYNl(new G3.XbU7b(G3.RFQ3AA8.KEY_TO_MOBILE_SUGGESTION_WITHOUT_TABS.getValue(), LNd998w.TO_MOBILE_REVAMP_MOBILE_NO_SCREEN_LOADED.getValue(), N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), data.getSource(), "-1", null, data.getFilterType().getValue(), null, null, null, null, null, 4000, null));
    }
}
