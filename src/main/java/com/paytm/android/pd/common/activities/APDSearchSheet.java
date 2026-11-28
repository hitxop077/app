package com.paytm.android.pd.common.activities;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.activity.NUIvmoc;
import androidx.activity.UjGBKKw;
import androidx.core.view.PxxW8Q1;
import by9d0b1.AAnYcst;
import com.paytm.android.pd.base.activities.APDBase;
import com.paytm.android.pd.common.activities.APDSearchSheet;
import com.paytm.android.pd.tomobilenew.fragments.BcXKTU;
import java.io.Serializable;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.pd.MPDSearchConfig;
import p760z3.Bv3FS;
import p760z3.RFQ3AA8;
import p760z3.VVpVRy;
import p761z4.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0003R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001b\u001a\u00020\u00168FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001f\u001a\u00020\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010\"\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b!\u0010\u001eR\u001b\u0010%\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u0018\u001a\u0004\b$\u0010\u001eR\u0011\u0010)\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006,"}, d2 = {"Lcom/paytm/android/pd/common/activities/APDSearchSheet;", "Lcom/paytm/android/pd/base/activities/APDBase;", "<init>", "()V", "", "unpHX", "", "color", "", "isLight", "vzUOf", "(IZ)V", "tEbMphw", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "Lcom/paytm/android/pd/tomobilenew/fragments/BcXKTU;", "njNibPNp", "Lcom/paytm/android/pd/tomobilenew/fragments/BcXKTU;", "searchSheetFragment", "Lnet/one97/paytm/common/entity/pd/MPDSearchConfig;", "vo5p9AUA", "Lkotlin/Lazy;", "xnFvJEz", "()Lnet/one97/paytm/common/entity/pd/MPDSearchConfig;", "searchConfig", "gmzPK", "ytgMq", "()Z", "isLaunchedForResult", "zYD7SXW6", "sRtu3PUY", "showContactIcon", "xINpNt2d", "i2VlO", "contactsEnabled", "Landroidx/core/view/PxxW8Q1;", "getWindowInsetsController", "()Landroidx/core/view/PxxW8Q1;", "windowInsetsController", "fdmP9GD", "MY3jR", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class APDSearchSheet extends APDBase {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int vskcqLTQ = 8;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public BcXKTU searchSheetFragment;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lazy searchConfig = LazyKt.lazy(new Function0() { // from class: D3.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return APDSearchSheet.jac3rpKK(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lazy isLaunchedForResult = LazyKt.lazy(new Function0() { // from class: D3.LNd998w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(APDSearchSheet.qLTwSRg(this.njNibPNp));
        }
    });

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Lazy showContactIcon = LazyKt.lazy(new Function0() { // from class: D3.N1vNRFSd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(APDSearchSheet.tsE7SX(this.njNibPNp));
        }
    });

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Lazy contactsEnabled = LazyKt.lazy(new Function0() { // from class: D3.XbU7b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(APDSearchSheet.fdmP9GD(this.njNibPNp));
        }
    });

    /* JADX INFO: renamed from: com.paytm.android.pd.common.activities.APDSearchSheet$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void aXYSYCVY(Companion companion, Context context, MPDSearchConfig mPDSearchConfig, boolean z10, boolean z11, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                z10 = true;
            }
            if ((i10 & 8) != 0) {
                z11 = true;
            }
            companion.eszJ2B0a(context, mPDSearchConfig, z10, z11);
        }

        public final void eLbhX59K(Context context, MPDSearchConfig searchConfig, AAnYcst launcher, boolean z10) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(searchConfig, "searchConfig");
            Intrinsics.checkNotNullParameter(launcher, "launcher");
            Intent intent = new Intent(context, (Class<?>) APDSearchSheet.class);
            intent.putExtra("searchConfig", searchConfig);
            intent.putExtra("isLaunchedForResult", true);
            intent.putExtra("show_contact_icon", z10);
            launcher.aXYSYCVY(intent);
        }

        public final void eszJ2B0a(Context context, MPDSearchConfig searchConfig, boolean z10, boolean z11) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(searchConfig, "searchConfig");
            Intent intent = new Intent(context, (Class<?>) APDSearchSheet.class);
            intent.putExtra("searchConfig", searchConfig);
            intent.putExtra("show_contact_icon", z10);
            intent.putExtra("contacts_enabled", z11);
            MY3jR.eszJ2B0a(intent, context);
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    public static final boolean c7YX1WU9(APDSearchSheet aPDSearchSheet, Resources it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return aPDSearchSheet.z4RQA();
    }

    public static final boolean fdmP9GD(APDSearchSheet aPDSearchSheet) {
        return aPDSearchSheet.getIntent().getBooleanExtra("contacts_enabled", true);
    }

    private final boolean i2VlO() {
        return ((Boolean) this.contactsEnabled.getValue()).booleanValue();
    }

    public static final MPDSearchConfig jac3rpKK(APDSearchSheet aPDSearchSheet) {
        Serializable serializableExtra = aPDSearchSheet.getIntent().getSerializableExtra("searchConfig");
        MPDSearchConfig mPDSearchConfig = serializableExtra instanceof MPDSearchConfig ? (MPDSearchConfig) serializableExtra : null;
        if (mPDSearchConfig == null) {
            return new MPDSearchConfig("SearchSheet", "SearchSheetCategory", new HashSet(), false, null, false, false, null, null, null, false, false, null, null, null, null, 65504, null);
        }
        return mPDSearchConfig;
    }

    public static final boolean nhkrxQ(APDSearchSheet aPDSearchSheet, Resources it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return aPDSearchSheet.z4RQA();
    }

    public static final boolean qLTwSRg(APDSearchSheet aPDSearchSheet) {
        return aPDSearchSheet.getIntent().getBooleanExtra("isLaunchedForResult", false);
    }

    private final boolean sRtu3PUY() {
        return ((Boolean) this.showContactIcon.getValue()).booleanValue();
    }

    private final void tEbMphw(int color, boolean isLight) {
        getWindow().setNavigationBarColor(color);
        getWindowInsetsController().zDWsfFRp(isLight);
    }

    public static final boolean tsE7SX(APDSearchSheet aPDSearchSheet) {
        return aPDSearchSheet.getIntent().getBooleanExtra("show_contact_icon", true);
    }

    private final void unpHX() {
        boolean z10 = !z4RQA();
        vzUOf(0, z10);
        tEbMphw(0, z10);
    }

    private final void vzUOf(int color, boolean isLight) {
        getWindow().setStatusBarColor(color);
        getWindowInsetsController().ivfTYNl(isLight);
    }

    public final PxxW8Q1 getWindowInsetsController() {
        View decorView = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        return new PxxW8Q1(getWindow(), decorView);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        BcXKTU bcXKTU = this.searchSheetFragment;
        if (bcXKTU == null || bcXKTU.qi41xwp()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.paytm.android.pd.base.activities.APDBase, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        UjGBKKw.MY3jR mY3jR = UjGBKKw.ivfTYNl;
        NUIvmoc.aXYSYCVY(this, mY3jR.eszJ2B0a(0, 0, new Function1() { // from class: D3.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(APDSearchSheet.nhkrxQ(this.njNibPNp, (Resources) obj));
            }
        }), mY3jR.eszJ2B0a(0, 0, new Function1() { // from class: D3.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(APDSearchSheet.c7YX1WU9(this.njNibPNp, (Resources) obj));
            }
        }));
        super.onCreate(savedInstanceState);
        RFQ3AA8.eszJ2B0a().eLbhX59K(this);
        unpHX();
        setContentView(VVpVRy.activity_search_sheet);
        BcXKTU bcXKTUEszJ2B0a = BcXKTU.INSTANCE.eszJ2B0a(xnFvJEz(), ytgMq(), sRtu3PUY(), i2VlO());
        this.searchSheetFragment = bcXKTUEszJ2B0a;
        getSupportFragmentManager().rtsRj().eTQUrp(true).n84TFkA9(Bv3FS.fragment_container, bcXKTUEszJ2B0a, "FPDNewSearchSheet").qLLw0g();
    }

    public final MPDSearchConfig xnFvJEz() {
        return (MPDSearchConfig) this.searchConfig.getValue();
    }

    public final boolean ytgMq() {
        return ((Boolean) this.isLaunchedForResult.getValue()).booleanValue();
    }
}
