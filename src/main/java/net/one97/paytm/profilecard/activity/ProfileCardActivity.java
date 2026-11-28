package net.one97.paytm.profilecard.activity;

import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.O5Z56VT6;
import androidx.lifecycle.RNKsLmd;
import com.pairip.VMRunner;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.landingpage.databinding.ActivityProfileCardBinding;
import net.one97.paytm.profilecard.activity.ProfileCardActivity;
import net.one97.paytm.profilecard.entity.LNd998w;
import net.one97.paytm.profilecard.uihelper.AliKj1I;
import net.one97.paytm.profilecard.utils.AAnYcst;
import net.one97.paytm.profilecard.utils.N1vNRFSd;
import net.one97.paytm.profilecard.viewmodel.ProfileCardViewModel;
import net.one97.paytm.utils.ROakya;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;
import p229he.JQAVH;
import p740yc.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u000b\u0010\u0004J\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0015\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u0017\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\"\u0010,\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0016\u00102\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u00101R\u001b\u00107\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b'\u00106R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lnet/one97/paytm/profilecard/activity/ProfileCardActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "Landroid/view/View$OnTouchListener;", "<init>", "()V", "", "i2VlO", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/view/View;", SFConstants.VIEW, "Landroid/view/MotionEvent;", GAUtil.EVENT, "", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "nhkrxQ", "Landroidx/lifecycle/O5Z56VT6;", "lifecycleScope", "xINpNt2d", "(Landroidx/lifecycle/O5Z56VT6;)V", "unpHX", "(Landroid/view/View;)V", "Lnet/one97/paytm/profilecard/viewmodel/MY3jR;", "njNibPNp", "Lnet/one97/paytm/profilecard/viewmodel/MY3jR;", "profileCardSingleton", "Lnet/one97/paytm/profilecard/uihelper/AliKj1I;", "vo5p9AUA", "Lnet/one97/paytm/profilecard/uihelper/AliKj1I;", "profileCardUiHelper", "Lnet/one97/paytm/landingpage/databinding/ActivityProfileCardBinding;", "gmzPK", "Lnet/one97/paytm/landingpage/databinding/ActivityProfileCardBinding;", "binding", "zYD7SXW6", "Z", "isPulseFire", "()Z", "setPulseFire", "(Z)V", "", "Ljava/lang/String;", "storefrontUiType", "Lnet/one97/paytm/profilecard/viewmodel/ProfileCardViewModel;", "fdmP9GD", "Lkotlin/Lazy;", "()Lnet/one97/paytm/profilecard/viewmodel/ProfileCardViewModel;", "viewModel", "", "vskcqLTQ", "I", "previousFingerPosition", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProfileCardActivity extends PaytmActivity implements View.OnTouchListener {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public ActivityProfileCardBinding binding;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public net.one97.paytm.profilecard.viewmodel.MY3jR profileCardSingleton;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public AliKj1I profileCardUiHelper;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public int previousFingerPosition;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public boolean isPulseFire;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String storefrontUiType = "v1";

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: ll.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ProfileCardActivity.c7YX1WU9(this.njNibPNp);
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public MY3jR(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    public static final ProfileCardViewModel c7YX1WU9(ProfileCardActivity profileCardActivity) {
        return (ProfileCardViewModel) new KpPYc30(profileCardActivity).eszJ2B0a(ProfileCardViewModel.class);
    }

    public static final void fdmP9GD(ProfileCardActivity profileCardActivity, View view) {
        new AAnYcst().q1ORKN(profileCardActivity, "pop_up", "cross_button_dismiss", null, "/upi_pop_up", "/", profileCardActivity.storefrontUiType, RFQ3AA8.aXYSYCVY().isDarkThemeEnabled(profileCardActivity));
        profileCardActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i2VlO() {
        gmzPK().getImageLoadLiveData().observe(this, new MY3jR(new Function1() { // from class: ll.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProfileCardActivity.xnFvJEz(this.njNibPNp, (String) obj);
            }
        }));
        gmzPK().getRetryLiveData().observe(this, new MY3jR(new Function1() { // from class: ll.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProfileCardActivity.sRtu3PUY(this.njNibPNp, (Boolean) obj);
            }
        }));
    }

    public static final Unit qLTwSRg(ProfileCardActivity profileCardActivity, LNd998w lNd998w) {
        lNd998w.eTQUrp("/upi_pop_up");
        AliKj1I aliKj1I = profileCardActivity.profileCardUiHelper;
        if (aliKj1I == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileCardUiHelper");
            aliKj1I = null;
        }
        Intrinsics.checkNotNull(lNd998w);
        aliKj1I.wtGiK9b(lNd998w, IMpOqqn.eszJ2B0a(profileCardActivity));
        return Unit.INSTANCE;
    }

    public static final Unit sRtu3PUY(ProfileCardActivity profileCardActivity, Boolean bool) {
        net.one97.paytm.profilecard.viewmodel.MY3jR mY3jR = profileCardActivity.profileCardSingleton;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileCardSingleton");
            mY3jR = null;
        }
        mY3jR.c1pvtY(profileCardActivity.storefrontUiType);
        return Unit.INSTANCE;
    }

    public static final Unit xnFvJEz(ProfileCardActivity profileCardActivity, String str) {
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        Intrinsics.checkNotNull(str);
        n1vNRFSd.osx7Pl0E(str, IMpOqqn.eszJ2B0a(profileCardActivity), profileCardActivity);
        return Unit.INSTANCE;
    }

    public static final void ytgMq(ProfileCardActivity profileCardActivity, View view) {
        new AAnYcst().q1ORKN(profileCardActivity, "pop_up", GAUtil.TAPPED_OUTSIDE_DISMISS, null, "/upi_pop_up", "/", profileCardActivity.storefrontUiType, RFQ3AA8.aXYSYCVY().isDarkThemeEnabled(profileCardActivity));
        profileCardActivity.finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.attachBaseContext(RFQ3AA8.aXYSYCVY().attachBaseContext(newBase));
    }

    public final ProfileCardViewModel gmzPK() {
        return (ProfileCardViewModel) this.viewModel.getValue();
    }

    public final void nhkrxQ() {
        ActivityProfileCardBinding activityProfileCardBinding = this.binding;
        if (activityProfileCardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityProfileCardBinding = null;
        }
        RelativeLayout relativeLayout = activityProfileCardBinding.profileCardActivityLayout;
        ROakya rOakya = ROakya.SURFACE_2;
        int i10 = p229he.LNd998w.transparent;
        relativeLayout.setBackgroundTintList(ColorStateList.valueOf(rOakya.resolveColor(this, i10, null, false)));
        ActivityProfileCardBinding activityProfileCardBinding2 = this.binding;
        if (activityProfileCardBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityProfileCardBinding2 = null;
        }
        activityProfileCardBinding2.profileCardClose.setImageTintList(ColorStateList.valueOf(ROakya.BACKGROUND_NEUTRAL_STRONG.resolveColor(this, i10, null, false)));
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        VMRunner.invoke("7Psok1RGEjBQ0hhj", new Object[]{this, savedInstanceState});
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ActivityProfileCardBinding activityProfileCardBinding = this.binding;
        ActivityProfileCardBinding activityProfileCardBinding2 = null;
        if (activityProfileCardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityProfileCardBinding = null;
        }
        if (activityProfileCardBinding.profileContainerLayoutActivity.accProfileContainer.getContentDescription() != null) {
            ActivityProfileCardBinding activityProfileCardBinding3 = this.binding;
            if (activityProfileCardBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityProfileCardBinding3 = null;
            }
            ConstraintLayout constraintLayout = activityProfileCardBinding3.profileContainerLayoutActivity.accProfileContainer;
            ActivityProfileCardBinding activityProfileCardBinding4 = this.binding;
            if (activityProfileCardBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityProfileCardBinding2 = activityProfileCardBinding4;
            }
            constraintLayout.setContentDescription(activityProfileCardBinding2.getRoot().getContext().getResources().getString(JQAVH.home_upi_popup_desc));
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent event) {
        ProfileCardActivity profileCardActivity;
        Intrinsics.checkNotNullParameter(event, "event");
        int rawY = (int) event.getRawY();
        int action = event.getAction() & 255;
        if (action == 0) {
            this.previousFingerPosition = rawY;
        } else if (action == 2) {
            if (this.previousFingerPosition - rawY < -20) {
                if (this.isPulseFire) {
                    profileCardActivity = this;
                } else {
                    profileCardActivity = this;
                    new AAnYcst().q1ORKN(profileCardActivity, "pop_up", GAUtil.KEY_SWIPE_DOWN_DISMISS, null, "/upi_pop_up", "/", this.storefrontUiType, RFQ3AA8.aXYSYCVY().isDarkThemeEnabled(this));
                    profileCardActivity.isPulseFire = true;
                }
                finish();
            } else {
                profileCardActivity = this;
            }
            profileCardActivity.previousFingerPosition = rawY;
        }
        return true;
    }

    public final void unpHX(View view) {
        view.startAnimation(AnimationUtils.loadAnimation(this, p229he.AAnYcst.profile_card_zoom_in));
    }

    public final void xINpNt2d(O5Z56VT6 lifecycleScope) {
        ActivityProfileCardBinding activityProfileCardBinding = this.binding;
        AliKj1I aliKj1I = null;
        if (activityProfileCardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityProfileCardBinding = null;
        }
        activityProfileCardBinding.profileCardClose.setOnClickListener(new View.OnClickListener() { // from class: ll.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProfileCardActivity.fdmP9GD(this.njNibPNp, view);
            }
        });
        AliKj1I aliKj1I2 = this.profileCardUiHelper;
        if (aliKj1I2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileCardUiHelper");
        } else {
            aliKj1I = aliKj1I2;
        }
        aliKj1I.dhljW(lifecycleScope);
    }
}
