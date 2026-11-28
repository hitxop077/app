package net.one97.paytm.oauth.activity;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.view.MenuItem;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.lifecycle.D4KLUvX;
import androidx.lifecycle.RNKsLmd;
import com.google.android.material.textfield.TextInputLayout;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.nio.charset.Charset;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.auth.WebLogin;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.activity.AJRChangePassword;
import net.one97.paytm.oauth.utils.AliKj1I;
import net.one97.paytm.oauth.utils.B7egvu;
import net.one97.paytm.oauth.utils.Db8eU7XV;
import net.one97.paytm.oauth.utils.GMtmhHQ;
import net.one97.paytm.oauth.utils.ItX6BnZf;
import net.one97.paytm.oauth.utils.O0DWnU;
import net.one97.paytm.oauth.utils.OAuthUtils;
import net.one97.paytm.oauth.utils.QChIE25g;
import net.one97.paytm.oauth.utils.UjGBKKw;
import net.one97.paytm.oauth.utils.ZKBAd;
import net.one97.paytm.oauth.view.PasswordStrengthLayout;
import net.one97.paytm.oauth.view.ProgressViewButton;
import net.one97.paytm.oauth.viewmodel.UpdatePasswordViewModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import org.json.JSONException;
import org.json.JSONObject;
import p261ig.JmXmcSi;
import p261ig.LNd998w;
import p261ig.N1vNRFSd;
import p261ig.NUIvmoc;
import p261ig.U080F;
import p261ig.VI3TfJlk;
import p261ig.VVpVRy;
import p475pg.W7Cnq5;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J%\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u0017\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010$\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0014¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00052\b\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b(\u0010)J\u0015\u0010,\u001a\u00020\u00052\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0005H\u0002¢\u0006\u0004\b.\u0010\u0004J\u000f\u0010/\u001a\u00020\u0005H\u0002¢\u0006\u0004\b/\u0010\u0004R\u0014\u00102\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b0\u00101R\u001b\u00108\u001a\u0002038FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0016\u0010;\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010:R\u0016\u0010?\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010:R\u0016\u0010A\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010:R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006F"}, d2 = {"Lnet/one97/paytm/oauth/activity/AJRChangePassword;", "Lnet/one97/paytm/oauth/activity/OAuthBaseActivity;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "initUI", "", "rIHX3", "()Z", "jac3rpKK", "pLwVUFgf", "", "action", "Ljava/util/ArrayList;", "labels", "lMYBjm1Z", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/MenuItem;", TooltipItemAddressModel.TYPE_ITEM, "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "onBackPressed", "Landroid/view/View;", SFConstants.VIEW, "onClick", "(Landroid/view/View;)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/paytm/network/model/IJRPaytmDataModel;", "dataModel", "onApiSuccess", "(Lcom/paytm/network/model/IJRPaytmDataModel;)V", "Lpg/U080F;", "model", "tsE7SX", "(Lpg/U080F;)V", "addObserver", "tEbMphw", "gmzPK", "Ljava/lang/String;", Item.KEY_TAG, "Lnet/one97/paytm/oauth/viewmodel/UpdatePasswordViewModel;", "zYD7SXW6", "Lkotlin/Lazy;", "vzUOf", "()Lnet/one97/paytm/oauth/viewmodel/UpdatePasswordViewModel;", "viewModel", "xINpNt2d", "Z", "currentPwdFlag", "fdmP9GD", "newPwdFlag", "vskcqLTQ", "newPwdCheckFlag", "pz7TsV", "isLogOutAllDevices", "Lmg/MY3jR;", "dNE3s", "Lmg/MY3jR;", "binding", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AJRChangePassword extends OAuthBaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public p385mg.MY3jR binding;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final String tag = "AJRChangePassword";

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Lazy viewModel = new B7egvu(new D4KLUvX(Reflection.getOrCreateKotlinClass(UpdatePasswordViewModel.class), new ItX6BnZf(this), new AliKj1I(this), new GMtmhHQ(null, this)));

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public boolean currentPwdFlag = true;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean newPwdFlag = true;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public boolean newPwdCheckFlag = true;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean isLogOutAllDevices = true;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements TextWatcher {
        public AAnYcst() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            PasswordStrengthLayout passwordStrengthLayout;
            Intrinsics.checkNotNullParameter(s10, "s");
            p385mg.MY3jR mY3jR = AJRChangePassword.this.binding;
            if (mY3jR != null && (passwordStrengthLayout = mY3jR.dNE3s) != null) {
                passwordStrengthLayout.zPJpxWz(s10.toString());
            }
            if (s10.length() == 1) {
                AJRChangePassword.this.lMYBjm1Z("new_password_entered", new ArrayList());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s10, int i10, int i11, int i12) {
            ImageView imageView;
            ImageView imageView2;
            Intrinsics.checkNotNullParameter(s10, "s");
            if (s10.length() == 0) {
                p385mg.MY3jR mY3jR = AJRChangePassword.this.binding;
                if (mY3jR == null || (imageView2 = mY3jR.zYD7SXW6) == null) {
                    return;
                }
                imageView2.setVisibility(4);
                return;
            }
            p385mg.MY3jR mY3jR2 = AJRChangePassword.this.binding;
            if (mY3jR2 == null || (imageView = mY3jR2.zYD7SXW6) == null) {
                return;
            }
            imageView.setVisibility(0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements TextWatcher {
        public MY3jR() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            Intrinsics.checkNotNullParameter(s10, "s");
            if (s10.length() == 1) {
                AJRChangePassword.this.lMYBjm1Z("current_password_entered", new ArrayList());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s10, int i10, int i11, int i12) {
            ImageView imageView;
            ImageView imageView2;
            Intrinsics.checkNotNullParameter(s10, "s");
            if (s10.length() == 0) {
                p385mg.MY3jR mY3jR = AJRChangePassword.this.binding;
                if (mY3jR == null || (imageView2 = mY3jR.zYD7SXW6) == null) {
                    return;
                }
                imageView2.setVisibility(4);
                return;
            }
            p385mg.MY3jR mY3jR2 = AJRChangePassword.this.binding;
            if (mY3jR2 == null || (imageView = mY3jR2.zYD7SXW6) == null) {
                return;
            }
            imageView.setVisibility(0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements TextWatcher {
        public RFQ3AA8() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            Intrinsics.checkNotNullParameter(s10, "s");
            if (s10.length() == 1) {
                AJRChangePassword.this.lMYBjm1Z("confirm_password_entered", new ArrayList());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s10, int i10, int i11, int i12) {
            ImageView imageView;
            ImageView imageView2;
            Intrinsics.checkNotNullParameter(s10, "s");
            if (s10.length() == 0) {
                p385mg.MY3jR mY3jR = AJRChangePassword.this.binding;
                if (mY3jR == null || (imageView2 = mY3jR.fdmP9GD) == null) {
                    return;
                }
                imageView2.setVisibility(4);
                return;
            }
            p385mg.MY3jR mY3jR2 = AJRChangePassword.this.binding;
            if (mY3jR2 == null || (imageView = mY3jR2.fdmP9GD) == null) {
                return;
            }
            imageView.setVisibility(0);
        }
    }

    public static final void dUMDR3(AJRChangePassword aJRChangePassword, View view) {
        AppCompatEditText appCompatEditText;
        AppCompatEditText appCompatEditText2;
        ImageView imageView;
        AppCompatEditText appCompatEditText3;
        ImageView imageView2;
        AppCompatEditText appCompatEditText4;
        p385mg.MY3jR mY3jR = aJRChangePassword.binding;
        if (mY3jR == null || (appCompatEditText2 = mY3jR.vskcqLTQ) == null || !appCompatEditText2.hasFocus()) {
            p385mg.MY3jR mY3jR2 = aJRChangePassword.binding;
            if (mY3jR2 == null || (appCompatEditText = mY3jR2.vskcqLTQ) == null) {
                return;
            }
            appCompatEditText.setText("");
            return;
        }
        if (!aJRChangePassword.currentPwdFlag) {
            p385mg.MY3jR mY3jR3 = aJRChangePassword.binding;
            if (mY3jR3 != null && (appCompatEditText4 = mY3jR3.vskcqLTQ) != null) {
                appCompatEditText4.setTransformationMethod(new PasswordTransformationMethod());
            }
            p385mg.MY3jR mY3jR4 = aJRChangePassword.binding;
            if (mY3jR4 != null && (imageView2 = mY3jR4.zYD7SXW6) != null) {
                imageView2.setImageResource(U080F.hidepasswrd);
            }
            aJRChangePassword.currentPwdFlag = true;
            return;
        }
        p385mg.MY3jR mY3jR5 = aJRChangePassword.binding;
        if (mY3jR5 != null && (appCompatEditText3 = mY3jR5.vskcqLTQ) != null) {
            appCompatEditText3.setTransformationMethod(null);
        }
        aJRChangePassword.currentPwdFlag = false;
        p385mg.MY3jR mY3jR6 = aJRChangePassword.binding;
        if (mY3jR6 == null || (imageView = mY3jR6.zYD7SXW6) == null) {
            return;
        }
        imageView.setImageResource(U080F.showpassword);
    }

    public static final void gWHlGdCk(AJRChangePassword aJRChangePassword, View view) {
        AppCompatEditText appCompatEditText;
        AppCompatEditText appCompatEditText2;
        ImageView imageView;
        AppCompatEditText appCompatEditText3;
        ImageView imageView2;
        AppCompatEditText appCompatEditText4;
        p385mg.MY3jR mY3jR = aJRChangePassword.binding;
        if (mY3jR == null || (appCompatEditText2 = mY3jR.xnFvJEz) == null || !appCompatEditText2.hasFocus()) {
            p385mg.MY3jR mY3jR2 = aJRChangePassword.binding;
            if (mY3jR2 == null || (appCompatEditText = mY3jR2.xnFvJEz) == null) {
                return;
            }
            appCompatEditText.setText("");
            return;
        }
        if (!aJRChangePassword.newPwdFlag) {
            p385mg.MY3jR mY3jR3 = aJRChangePassword.binding;
            if (mY3jR3 != null && (appCompatEditText4 = mY3jR3.xnFvJEz) != null) {
                appCompatEditText4.setTransformationMethod(new PasswordTransformationMethod());
            }
            p385mg.MY3jR mY3jR4 = aJRChangePassword.binding;
            if (mY3jR4 != null && (imageView2 = mY3jR4.zYD7SXW6) != null) {
                imageView2.setImageResource(U080F.hidepasswrd);
            }
            aJRChangePassword.newPwdFlag = true;
            return;
        }
        p385mg.MY3jR mY3jR5 = aJRChangePassword.binding;
        if (mY3jR5 != null && (appCompatEditText3 = mY3jR5.xnFvJEz) != null) {
            appCompatEditText3.setTransformationMethod(null);
        }
        aJRChangePassword.newPwdFlag = false;
        p385mg.MY3jR mY3jR6 = aJRChangePassword.binding;
        if (mY3jR6 == null || (imageView = mY3jR6.zYD7SXW6) == null) {
            return;
        }
        imageView.setImageResource(U080F.showpassword);
    }

    public static final void iKLSkMU1(AJRChangePassword aJRChangePassword, View view, boolean z10) {
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        if (!z10) {
            p385mg.MY3jR mY3jR = aJRChangePassword.binding;
            if (mY3jR == null || (imageView3 = mY3jR.zYD7SXW6) == null) {
                return;
            }
            imageView3.setImageResource(U080F.cross_grey);
            return;
        }
        if (aJRChangePassword.currentPwdFlag) {
            p385mg.MY3jR mY3jR2 = aJRChangePassword.binding;
            if (mY3jR2 == null || (imageView2 = mY3jR2.zYD7SXW6) == null) {
                return;
            }
            imageView2.setImageResource(U080F.hidepasswrd);
            return;
        }
        p385mg.MY3jR mY3jR3 = aJRChangePassword.binding;
        if (mY3jR3 == null || (imageView = mY3jR3.zYD7SXW6) == null) {
            return;
        }
        imageView.setImageResource(U080F.showpassword);
    }

    private final void initUI() {
        ProgressViewButton progressViewButton;
        TextInputLayout textInputLayout;
        TextInputLayout textInputLayout2;
        TextInputLayout textInputLayout3;
        TextView textView;
        ProgressViewButton progressViewButton2;
        TextView textView2;
        CheckBox checkBox;
        ImageView imageView;
        AppCompatEditText appCompatEditText;
        ImageView imageView2;
        AppCompatEditText appCompatEditText2;
        ImageView imageView3;
        AppCompatEditText appCompatEditText3;
        ImageView imageView4;
        setTitle(getResources().getString(NUIvmoc.change_password));
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.sMxPLer(true);
            supportActionBar.oyaOvpOs(new ColorDrawable(getResources().getColor(VVpVRy.white)));
            supportActionBar.eTQUrp(1.0f);
        }
        this.isLogOutAllDevices = LNd998w.bsO5Vo().xtDvlagA();
        p385mg.MY3jR mY3jR = this.binding;
        if (mY3jR != null && (imageView4 = mY3jR.zYD7SXW6) != null) {
            imageView4.setVisibility(0);
            imageView4.setImageResource(U080F.hidepasswrd);
        }
        p385mg.MY3jR mY3jR2 = this.binding;
        if (mY3jR2 != null && (appCompatEditText3 = mY3jR2.vskcqLTQ) != null) {
            appCompatEditText3.setVisibility(0);
            appCompatEditText3.requestFocus();
            appCompatEditText3.addTextChangedListener(new MY3jR());
            appCompatEditText3.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: jg.MY3jR
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z10) {
                    AJRChangePassword.iKLSkMU1(this.njNibPNp, view, z10);
                }
            });
        }
        p385mg.MY3jR mY3jR3 = this.binding;
        if (mY3jR3 != null && (imageView3 = mY3jR3.zYD7SXW6) != null) {
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: jg.AAnYcst
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AJRChangePassword.dUMDR3(this.njNibPNp, view);
                }
            });
        }
        p385mg.MY3jR mY3jR4 = this.binding;
        if (mY3jR4 != null && (appCompatEditText2 = mY3jR4.xnFvJEz) != null) {
            appCompatEditText2.setFilters(new InputFilter[]{OAuthUtils.aXYSYCVY});
            appCompatEditText2.addTextChangedListener(new AAnYcst());
            appCompatEditText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: jg.RFQ3AA8
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z10) {
                    AJRChangePassword.utI2b6(this.njNibPNp, view, z10);
                }
            });
        }
        p385mg.MY3jR mY3jR5 = this.binding;
        if (mY3jR5 != null && (imageView2 = mY3jR5.zYD7SXW6) != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: jg.LNd998w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AJRChangePassword.gWHlGdCk(this.njNibPNp, view);
                }
            });
        }
        p385mg.MY3jR mY3jR6 = this.binding;
        if (mY3jR6 != null && (appCompatEditText = mY3jR6.cOkM2) != null) {
            appCompatEditText.setFilters(new InputFilter[]{OAuthUtils.aXYSYCVY});
            appCompatEditText.addTextChangedListener(new RFQ3AA8());
            appCompatEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: jg.N1vNRFSd
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z10) {
                    AJRChangePassword.jjhZYMmG(this.njNibPNp, view, z10);
                }
            });
        }
        p385mg.MY3jR mY3jR7 = this.binding;
        if (mY3jR7 != null && (imageView = mY3jR7.fdmP9GD) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: jg.XbU7b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AJRChangePassword.xDFeab8G(this.njNibPNp, view);
                }
            });
        }
        p385mg.MY3jR mY3jR8 = this.binding;
        if (mY3jR8 != null && (checkBox = mY3jR8.gmzPK) != null) {
            String string = getString(NUIvmoc.check_box_log_out_heading);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = getString(NUIvmoc.check_box_log_out_subheading);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            ZKBAd.zDWsfFRp(checkBox, string, string2);
            checkBox.setChecked(LNd998w.bsO5Vo().xtDvlagA());
            checkBox.setOnClickListener(new View.OnClickListener() { // from class: jg.W7Cnq5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AJRChangePassword.qfNLGfG(this.njNibPNp, view);
                }
            });
        }
        p385mg.MY3jR mY3jR9 = this.binding;
        if (mY3jR9 != null && (textView2 = mY3jR9.pz7TsV) != null) {
            textView2.setOnClickListener(this);
        }
        p385mg.MY3jR mY3jR10 = this.binding;
        if (mY3jR10 != null && (progressViewButton2 = mY3jR10.vo5p9AUA) != null) {
            progressViewButton2.setButtonText(getString(NUIvmoc.label_update_password));
        }
        p385mg.MY3jR mY3jR11 = this.binding;
        if (mY3jR11 != null && (textView = mY3jR11.pz7TsV) != null) {
            textView.setText(NUIvmoc.forgot_password);
        }
        p385mg.MY3jR mY3jR12 = this.binding;
        if (mY3jR12 != null && (textInputLayout3 = mY3jR12.sRtu3PUY) != null) {
            textInputLayout3.setHint(getString(NUIvmoc.current_password));
        }
        p385mg.MY3jR mY3jR13 = this.binding;
        if (mY3jR13 != null && (textInputLayout2 = mY3jR13.ytgMq) != null) {
            textInputLayout2.setHint(getString(NUIvmoc.new_paytm_password));
        }
        p385mg.MY3jR mY3jR14 = this.binding;
        if (mY3jR14 != null && (textInputLayout = mY3jR14.lw3QOa) != null) {
            textInputLayout.setHint(getString(NUIvmoc.retype_new_password));
        }
        p385mg.MY3jR mY3jR15 = this.binding;
        if (mY3jR15 == null || (progressViewButton = mY3jR15.vo5p9AUA) == null) {
            return;
        }
        progressViewButton.setOnClickListener(this);
    }

    private final void jac3rpKK() {
        AppCompatEditText appCompatEditText;
        AppCompatEditText appCompatEditText2;
        AppCompatEditText appCompatEditText3;
        p385mg.MY3jR mY3jR = this.binding;
        if (mY3jR != null && (appCompatEditText3 = mY3jR.vskcqLTQ) != null) {
            appCompatEditText3.setText("");
        }
        p385mg.MY3jR mY3jR2 = this.binding;
        if (mY3jR2 != null && (appCompatEditText2 = mY3jR2.xnFvJEz) != null) {
            appCompatEditText2.setText("");
        }
        p385mg.MY3jR mY3jR3 = this.binding;
        if (mY3jR3 == null || (appCompatEditText = mY3jR3.cOkM2) == null) {
            return;
        }
        appCompatEditText.setText("");
    }

    public static final void jjhZYMmG(AJRChangePassword aJRChangePassword, View view, boolean z10) {
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        ImageView imageView4;
        p385mg.MY3jR mY3jR = aJRChangePassword.binding;
        if (mY3jR != null && (imageView4 = mY3jR.fdmP9GD) != null) {
            imageView4.setVisibility(0);
        }
        if (!z10) {
            p385mg.MY3jR mY3jR2 = aJRChangePassword.binding;
            if (mY3jR2 == null || (imageView3 = mY3jR2.fdmP9GD) == null) {
                return;
            }
            imageView3.setImageResource(U080F.cross_grey);
            return;
        }
        if (aJRChangePassword.newPwdCheckFlag) {
            p385mg.MY3jR mY3jR3 = aJRChangePassword.binding;
            if (mY3jR3 == null || (imageView2 = mY3jR3.fdmP9GD) == null) {
                return;
            }
            imageView2.setImageResource(U080F.hidepasswrd);
            return;
        }
        p385mg.MY3jR mY3jR4 = aJRChangePassword.binding;
        if (mY3jR4 == null || (imageView = mY3jR4.fdmP9GD) == null) {
            return;
        }
        imageView.setImageResource(U080F.showpassword);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void lMYBjm1Z(String action, ArrayList labels) {
        OauthModule.uTIfLNK0().sendGAMultipleLabelEvent(OauthModule.uTIfLNK0().getApplicationContext(), "change_password_security", action, labels, null, "/change_password_security", "oauth", null);
    }

    private final void pLwVUFgf() {
        try {
            ArrayList arrayList = new ArrayList();
            if (this.isLogOutAllDevices) {
                O0DWnU.uYRSwDm(O0DWnU.eszJ2B0a, Lx1jI.iQPti(this), null, 2, null);
                OauthModule.uTIfLNK0().onLogout(this, false, null);
                N1vNRFSd.eszJ2B0a(OauthModule.uTIfLNK0(), this, false, "/change_password_security", true, null, 16, null);
                arrayList.add("logout_all");
            } else {
                N1vNRFSd.eszJ2B0a(OauthModule.uTIfLNK0(), this, false, "/change_password_security", false, null, 16, null);
                arrayList.add("logout_none");
            }
            lMYBjm1Z("password_change_success", arrayList);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static final void qfNLGfG(AJRChangePassword aJRChangePassword, View view) {
        CheckBox checkBox;
        boolean z10 = !aJRChangePassword.isLogOutAllDevices;
        aJRChangePassword.isLogOutAllDevices = z10;
        p385mg.MY3jR mY3jR = aJRChangePassword.binding;
        if (mY3jR == null || (checkBox = mY3jR.gmzPK) == null) {
            return;
        }
        checkBox.setChecked(z10);
    }

    private final boolean rIHX3() {
        String string;
        AppCompatEditText appCompatEditText;
        AppCompatEditText appCompatEditText2;
        AppCompatEditText appCompatEditText3;
        p385mg.MY3jR mY3jR = this.binding;
        String strValueOf = String.valueOf((mY3jR == null || (appCompatEditText3 = mY3jR.vskcqLTQ) == null) ? null : appCompatEditText3.getText());
        p385mg.MY3jR mY3jR2 = this.binding;
        String strValueOf2 = String.valueOf((mY3jR2 == null || (appCompatEditText2 = mY3jR2.xnFvJEz) == null) ? null : appCompatEditText2.getText());
        p385mg.MY3jR mY3jR3 = this.binding;
        String strValueOf3 = String.valueOf((mY3jR3 == null || (appCompatEditText = mY3jR3.cOkM2) == null) ? null : appCompatEditText.getText());
        if (TextUtils.isEmpty(strValueOf) || TextUtils.isEmpty(strValueOf2) || TextUtils.isEmpty(strValueOf3)) {
            string = getResources().getString(NUIvmoc.fill_all_fields);
        } else if (!Intrinsics.areEqual(strValueOf2, strValueOf3)) {
            string = getResources().getString(NUIvmoc.password_do_not_match);
        } else if (strValueOf2.length() < Db8eU7XV.Companion.zPJpxWz()) {
            string = getString(NUIvmoc.lbl_error_new_pwd_less_five);
        } else {
            string = Intrinsics.areEqual(strValueOf, strValueOf2) ? getResources().getString(NUIvmoc.new_password_same_msg) : "";
        }
        if (TextUtils.isEmpty(string)) {
            return true;
        }
        Lx1jI.iu8f9oI(this, "", string);
        ArrayList arrayList = new ArrayList();
        p385mg.MY3jR mY3jR4 = this.binding;
        PasswordStrengthLayout passwordStrengthLayout = mY3jR4 != null ? mY3jR4.dNE3s : null;
        Intrinsics.checkNotNull(passwordStrengthLayout);
        arrayList.add(passwordStrengthLayout.getPasswordStrengthText());
        arrayList.add(string);
        arrayList.add(CJRConstants.APP);
        lMYBjm1Z(Ac.RFQ3AA8.DG_SIP_SAVE_CLICKED, arrayList);
        return false;
    }

    public static final void rNBr2J6(AJRChangePassword aJRChangePassword, DialogInterface dialogInterface, int i10) {
        aJRChangePassword.tEbMphw();
    }

    public static final void rVVCuD(AJRChangePassword aJRChangePassword, DialogInterface dialogInterface, int i10) {
        aJRChangePassword.setResult(-1);
        aJRChangePassword.finish();
        aJRChangePassword.pLwVUFgf();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void unpHX(AJRChangePassword aJRChangePassword, JmXmcSi jmXmcSi) {
        ProgressViewButton progressViewButton;
        if (jmXmcSi != null) {
            p385mg.MY3jR mY3jR = aJRChangePassword.binding;
            if (mY3jR != null && (progressViewButton = mY3jR.vo5p9AUA) != null) {
                progressViewButton.q1ORKN();
            }
            if (jmXmcSi.eszJ2B0a == 101) {
                aJRChangePassword.onApiSuccess((IJRPaytmDataModel) jmXmcSi.aXYSYCVY);
                return;
            }
            T t10 = jmXmcSi.aXYSYCVY;
            Intrinsics.checkNotNull(t10, "null cannot be cast to non-null type net.one97.paytm.oauth.models.ErrorModel");
            aJRChangePassword.tsE7SX((p475pg.U080F) t10);
        }
    }

    public static final void utI2b6(AJRChangePassword aJRChangePassword, View view, boolean z10) {
        ImageView imageView;
        ImageView imageView2;
        PasswordStrengthLayout passwordStrengthLayout;
        PasswordStrengthLayout passwordStrengthLayout2;
        ImageView imageView3;
        ImageView imageView4;
        p385mg.MY3jR mY3jR = aJRChangePassword.binding;
        if (mY3jR != null && (imageView4 = mY3jR.zYD7SXW6) != null) {
            imageView4.setVisibility(0);
        }
        if (!z10) {
            p385mg.MY3jR mY3jR2 = aJRChangePassword.binding;
            if (mY3jR2 != null && (imageView3 = mY3jR2.zYD7SXW6) != null) {
                imageView3.setImageResource(U080F.cross_grey);
            }
            p385mg.MY3jR mY3jR3 = aJRChangePassword.binding;
            if (mY3jR3 == null || (passwordStrengthLayout2 = mY3jR3.dNE3s) == null) {
                return;
            }
            passwordStrengthLayout2.setVisibility(8);
            return;
        }
        p385mg.MY3jR mY3jR4 = aJRChangePassword.binding;
        if (mY3jR4 != null && (passwordStrengthLayout = mY3jR4.dNE3s) != null) {
            passwordStrengthLayout.setVisibility(0);
        }
        if (aJRChangePassword.newPwdFlag) {
            p385mg.MY3jR mY3jR5 = aJRChangePassword.binding;
            if (mY3jR5 == null || (imageView2 = mY3jR5.zYD7SXW6) == null) {
                return;
            }
            imageView2.setImageResource(U080F.hidepasswrd);
            return;
        }
        p385mg.MY3jR mY3jR6 = aJRChangePassword.binding;
        if (mY3jR6 == null || (imageView = mY3jR6.zYD7SXW6) == null) {
            return;
        }
        imageView.setImageResource(U080F.showpassword);
    }

    public static final void xDFeab8G(AJRChangePassword aJRChangePassword, View view) {
        AppCompatEditText appCompatEditText;
        AppCompatEditText appCompatEditText2;
        ImageView imageView;
        AppCompatEditText appCompatEditText3;
        ImageView imageView2;
        AppCompatEditText appCompatEditText4;
        p385mg.MY3jR mY3jR = aJRChangePassword.binding;
        if (mY3jR == null || (appCompatEditText2 = mY3jR.cOkM2) == null || !appCompatEditText2.hasFocus()) {
            p385mg.MY3jR mY3jR2 = aJRChangePassword.binding;
            if (mY3jR2 == null || (appCompatEditText = mY3jR2.cOkM2) == null) {
                return;
            }
            appCompatEditText.setText("");
            return;
        }
        if (!aJRChangePassword.newPwdCheckFlag) {
            p385mg.MY3jR mY3jR3 = aJRChangePassword.binding;
            if (mY3jR3 != null && (appCompatEditText4 = mY3jR3.cOkM2) != null) {
                appCompatEditText4.setTransformationMethod(new PasswordTransformationMethod());
            }
            p385mg.MY3jR mY3jR4 = aJRChangePassword.binding;
            if (mY3jR4 != null && (imageView2 = mY3jR4.fdmP9GD) != null) {
                imageView2.setImageResource(U080F.hidepasswrd);
            }
            aJRChangePassword.newPwdCheckFlag = true;
            return;
        }
        p385mg.MY3jR mY3jR5 = aJRChangePassword.binding;
        if (mY3jR5 != null && (appCompatEditText3 = mY3jR5.cOkM2) != null) {
            appCompatEditText3.setTransformationMethod(null);
        }
        aJRChangePassword.newPwdCheckFlag = false;
        p385mg.MY3jR mY3jR6 = aJRChangePassword.binding;
        if (mY3jR6 == null || (imageView = mY3jR6.fdmP9GD) == null) {
            return;
        }
        imageView.setImageResource(U080F.showpassword);
    }

    public final void addObserver() {
        vzUOf().wsnPLH().observe(this, new RNKsLmd() { // from class: jg.GU39Hcg
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                AJRChangePassword.unpHX(this.njNibPNp, (JmXmcSi) obj);
            }
        });
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1) {
            Bundle bundleExtra = data != null ? data.getBundleExtra("resultant activity_bundle") : null;
            if (bundleExtra == null || !bundleExtra.getBoolean("is_token_expire", false)) {
                return;
            }
            tEbMphw();
        }
    }

    public final void onApiSuccess(IJRPaytmDataModel dataModel) {
        PasswordStrengthLayout passwordStrengthLayout;
        if (dataModel instanceof W7Cnq5) {
            W7Cnq5 w7Cnq5 = (W7Cnq5) dataModel;
            if (!StringsKt.equals(WebLogin.RESPONSE_CODE_SUCCESS, w7Cnq5.getmResponseCode(), true)) {
                ArrayList arrayList = new ArrayList();
                p385mg.MY3jR mY3jR = this.binding;
                passwordStrengthLayout = mY3jR != null ? mY3jR.dNE3s : null;
                Intrinsics.checkNotNull(passwordStrengthLayout);
                arrayList.add(passwordStrengthLayout.getPasswordStrengthText());
                arrayList.add(w7Cnq5.getMessage());
                arrayList.add("api");
                arrayList.add(w7Cnq5.getmResponseCode());
                lMYBjm1Z(Ac.RFQ3AA8.DG_SIP_SAVE_CLICKED, arrayList);
                Lx1jI.iu8f9oI(this, "", w7Cnq5.getMessage());
                jac3rpKK();
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            p385mg.MY3jR mY3jR2 = this.binding;
            passwordStrengthLayout = mY3jR2 != null ? mY3jR2.dNE3s : null;
            Intrinsics.checkNotNull(passwordStrengthLayout);
            arrayList2.add(passwordStrengthLayout.getPasswordStrengthText());
            arrayList2.add("api");
            lMYBjm1Z(Ac.RFQ3AA8.DG_SIP_SAVE_CLICKED, arrayList2);
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setCancelable(false);
            builder.setMessage(NUIvmoc.msg_password_changed_from_profile).setCancelable(false);
            builder.setPositiveButton(getResources().getString(NUIvmoc.f3836ok), new DialogInterface.OnClickListener() { // from class: jg.JQAVH
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    AJRChangePassword.rVVCuD(this.njNibPNp, dialogInterface, i10);
                }
            });
            builder.show();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        lMYBjm1Z("back_button_clicked", new ArrayList());
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getId() == VI3TfJlk.btn_save) {
            if (rIHX3()) {
                OAuthUtils.bsO5Vo(this);
                tEbMphw();
                return;
            }
            return;
        }
        if (view.getId() == VI3TfJlk.forgot_password_txt) {
            lMYBjm1Z("forgot_password_clicked", new ArrayList());
            Intent intent = new Intent(this, (Class<?>) ForgotPasswordContainerActivity.class);
            intent.putExtra(SFMiYa.OAUTH_EXTRA_PREVIOUS_SCREEN_NAME, "/change_password_security");
            intent.putExtra("is_change_password", true);
            startActivity(intent);
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        ScrollView scrollViewAXYSYCVY;
        super.onCreate(savedInstanceState);
        p385mg.MY3jR mY3jRELbhX59K = p385mg.MY3jR.eLbhX59K(getLayoutInflater());
        this.binding = mY3jRELbhX59K;
        if (mY3jRELbhX59K != null && (scrollViewAXYSYCVY = mY3jRELbhX59K.getRoot()) != null) {
            setContentView(scrollViewAXYSYCVY);
        }
        initUI();
        addObserver();
        ldrPnFf5("/change_password_security");
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        onBackPressed();
        return true;
    }

    public final void tEbMphw() {
        AppCompatEditText appCompatEditText;
        AppCompatEditText appCompatEditText2;
        ProgressViewButton progressViewButton;
        p385mg.MY3jR mY3jR = this.binding;
        if (mY3jR != null && (progressViewButton = mY3jR.vo5p9AUA) != null) {
            progressViewButton.qLLw0g();
        }
        UpdatePasswordViewModel updatePasswordViewModelVzUOf = vzUOf();
        p385mg.MY3jR mY3jR2 = this.binding;
        Editable text = null;
        String strValueOf = String.valueOf((mY3jR2 == null || (appCompatEditText2 = mY3jR2.vskcqLTQ) == null) ? null : appCompatEditText2.getText());
        p385mg.MY3jR mY3jR3 = this.binding;
        if (mY3jR3 != null && (appCompatEditText = mY3jR3.xnFvJEz) != null) {
            text = appCompatEditText.getText();
        }
        updatePasswordViewModelVzUOf.q621agW(strValueOf, String.valueOf(text), this.isLogOutAllDevices, false);
    }

    public final void tsE7SX(p475pg.U080F model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (getLifecycle().aXYSYCVY().isAtLeast(androidx.lifecycle.VI3TfJlk.AAnYcst.RESUMED) && !OAuthUtils.jdF33N(this, null, model.getCustomError())) {
            if (UjGBKKw.oZ7qYn(model)) {
                if (OAuthUtils.fk0tr()) {
                    OauthModule.uTIfLNK0().signOutAndLogin(this, true, OAuthUtils.GU39Hcg.SESSION_TIME_OUT);
                    return;
                } else {
                    N1vNRFSd.eszJ2B0a(OauthModule.uTIfLNK0(), this, false, "/change_password_security", true, null, 16, null);
                    return;
                }
            }
            if (model.getStatus() == -1) {
                String string = getString(NUIvmoc.no_connection);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = getString(NUIvmoc.no_internet);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                OAuthUtils.yiLiUsMh(this, string, string2, new DialogInterface.OnClickListener() { // from class: jg.HicDZW
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        AJRChangePassword.rNBr2J6(this.njNibPNp, dialogInterface, i10);
                    }
                });
                return;
            }
            if (model.getCustomError() == null) {
                Lx1jI.iu8f9oI(this, getString(NUIvmoc.oauth_error), getString(NUIvmoc.some_went_wrong));
                return;
            }
            byte[] bArr = model.getCustomError().networkResponse.data;
            Intrinsics.checkNotNull(bArr);
            Charset charset = Charsets.UTF_8;
            if (TextUtils.isEmpty(new String(bArr, charset))) {
                Lx1jI.iu8f9oI(this, getString(NUIvmoc.oauth_error), getString(NUIvmoc.some_went_wrong));
                return;
            }
            try {
                String string3 = new JSONObject(new String(bArr, charset)).getString("responseCode");
                int status = model.getStatus();
                Integer num = QChIE25g.oZ7qYn;
                if (num != null && status == num.intValue() && (Intrinsics.areEqual(string3, "BE1422002") || Intrinsics.areEqual(string3, "BE1422003"))) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("is_token_expire", true);
                    OauthModule.uTIfLNK0().handleSessionTimeOut(this, model.getCustomError(), null, bundle, false, true);
                    return;
                }
                Lx1jI.iu8f9oI(this, getString(NUIvmoc.oauth_error), getString(NUIvmoc.some_went_wrong));
            } catch (JSONException unused) {
                Lx1jI.iu8f9oI(this, getString(NUIvmoc.oauth_error), getString(NUIvmoc.some_went_wrong));
            }
        }
    }

    public final UpdatePasswordViewModel vzUOf() {
        return (UpdatePasswordViewModel) this.viewModel.getValue();
    }
}
