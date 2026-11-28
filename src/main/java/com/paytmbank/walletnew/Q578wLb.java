package com.paytmbank.walletnew;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.textfield.TextInputLayout;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.P2bListenerProvider;
import com.paytmbank.walletnew.utilitycommon.i;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.wallet.CJRBankDetailsResponse;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 Ä\u00012\u00060\u0001j\u0002`\u00022\u00020\u00032\u00020\u0004:\u0004Å\u0001Æ\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\t2\u000e\u0010\u000e\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0006J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0006J\u000f\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0006J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u0006J\u0017\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\tH\u0002¢\u0006\u0004\b!\u0010\u0006J\u000f\u0010\"\u001a\u00020\tH\u0002¢\u0006\u0004\b\"\u0010\u0006J\u001f\u0010&\u001a\u00020\t2\u000e\u0010%\u001a\n\u0018\u00010#j\u0004\u0018\u0001`$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\tH\u0002¢\u0006\u0004\b(\u0010\u0006J\u0017\u0010)\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b)\u0010 J\u0019\u0010+\u001a\u00020\t2\b\u0010*\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b+\u0010\u001bJ\u000f\u0010,\u001a\u00020\tH\u0002¢\u0006\u0004\b,\u0010\u0006J\u000f\u0010-\u001a\u00020\tH\u0002¢\u0006\u0004\b-\u0010\u0006J#\u00102\u001a\u00020\t2\u0006\u0010/\u001a\u00020.2\n\u00101\u001a\u0006\u0012\u0002\b\u000300H\u0002¢\u0006\u0004\b2\u00103J\u001f\u00106\u001a\u00020\t2\u0006\u00105\u001a\u0002042\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b6\u00107J%\u00109\u001a\u00020\t2\n\u00101\u001a\u0006\u0012\u0002\b\u0003002\b\u00108\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\tH\u0002¢\u0006\u0004\b;\u0010\u0006J-\u0010B\u001a\u0004\u0018\u00010\u00072\u0006\u0010=\u001a\u00020<2\b\u0010?\u001a\u0004\u0018\u00010>2\b\u0010A\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0004\bB\u0010CJ\u0019\u0010D\u001a\u00020\t2\b\u0010A\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0004\bD\u0010EJ\u0017\u0010G\u001a\u00020\t2\u0006\u0010F\u001a\u00020\u0007H\u0016¢\u0006\u0004\bG\u0010\u000bJ\u0017\u0010J\u001a\u00020\t2\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bJ\u0010KJ)\u0010P\u001a\u00020\t2\u0006\u0010L\u001a\u00020\u00122\u0006\u0010M\u001a\u00020\u00122\b\u0010O\u001a\u0004\u0018\u00010NH\u0016¢\u0006\u0004\bP\u0010QJ\u001f\u0010S\u001a\u00020\t2\u000e\u0010R\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\rH\u0016¢\u0006\u0004\bS\u0010\u0010J\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010T\u001a\u00020\tH\u0016¢\u0006\u0004\bT\u0010\u0006J\u000f\u0010U\u001a\u00020\tH\u0016¢\u0006\u0004\bU\u0010\u0006J\u000f\u0010V\u001a\u00020\tH\u0016¢\u0006\u0004\bV\u0010\u0006J\u000f\u0010W\u001a\u00020\tH\u0016¢\u0006\u0004\bW\u0010\u0006J\u000f\u0010X\u001a\u00020\tH\u0016¢\u0006\u0004\bX\u0010\u0006J\u0019\u0010Z\u001a\u00020\t2\b\u0010Y\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\bZ\u0010\u001bJ\u0019\u0010]\u001a\u00020\t2\b\u0010\\\u001a\u0004\u0018\u00010[H\u0016¢\u0006\u0004\b]\u0010^J\u000f\u0010_\u001a\u00020\tH\u0016¢\u0006\u0004\b_\u0010\u0006J\u000f\u0010`\u001a\u00020\tH\u0016¢\u0006\u0004\b`\u0010\u0006J\u001f\u0010b\u001a\u00020\t2\u000e\u0010a\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\rH\u0016¢\u0006\u0004\bb\u0010\u0010J\u0015\u0010T\u001a\u00020\t2\u0006\u0010c\u001a\u00020\u001d¢\u0006\u0004\bT\u0010 R\u0018\u0010f\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010h\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010eR\u0018\u0010j\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010eR\u0018\u0010n\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0018\u0010p\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010mR\u0018\u0010r\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010mR\u0018\u0010v\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0018\u0010z\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0018\u0010~\u001a\u0004\u0018\u00010{8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u001b\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0080\u0001R\u001b\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0080\u0001R\u0019\u0010\u0088\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0017\u0010\u008b\u0001\u001a\u00020\u00128\u0002X\u0082D¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0017\u0010\u008d\u0001\u001a\u00020\u00128\u0002X\u0082D¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008a\u0001R\u0017\u0010\u008f\u0001\u001a\u00020\u00128\u0002X\u0082D¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008a\u0001R\u0019\u0010\u0091\u0001\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u008a\u0001R\u001a\u0010\u0093\u0001\u001a\u0004\u0018\u00010{8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0092\u0001\u0010}R\u001c\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0094\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001c\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0094\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0096\u0001R\u001c\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u0094\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u0096\u0001R\u001c\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u0094\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u0096\u0001R\u001c\u0010¡\u0001\u001a\u0005\u0018\u00010\u009e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u001c\u0010¥\u0001\u001a\u0005\u0018\u00010¢\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u001b\u0010§\u0001\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010\u0080\u0001R\u001b\u0010©\u0001\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010\u0080\u0001R\u001c\u0010\u00ad\u0001\u001a\u0005\u0018\u00010ª\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u001b\u0010°\u0001\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u0019\u0010²\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010\u0087\u0001R\u001b\u0010´\u0001\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010\u0080\u0001R\u001b\u0010¶\u0001\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010¯\u0001R\u001a\u0010¸\u0001\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b·\u0001\u0010yR \u0010»\u0001\u001a\u000b ¹\u0001*\u0004\u0018\u00010\u00180\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0001\u0010\u0080\u0001R*\u0010Ã\u0001\u001a\u00030¼\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b½\u0001\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001\"\u0006\bÁ\u0001\u0010Â\u0001¨\u0006Ç\u0001"}, d2 = {"Lcom/paytmbank/walletnew/Q578wLb;", "Lcom/paytmbank/walletnew/W8ZYB;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankFragment;", "Landroid/view/View$OnClickListener;", "Lcom/paytmbank/walletnew/EqoNERY;", "<init>", "()V", "Landroid/view/View;", SFConstants.VIEW, "", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(Landroid/view/View;)V", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/walletnew/walletlibalias/WalletNetworkCustomError;", "volleyError1", "oTNo2", "(Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)V", "fNlKEW8", "", "flag", "y2LsG", "(I)V", "k1LND7E1", "lF33E", "", "msg", "zHXKq7", "(Ljava/lang/String;)V", "mEx3H", "", "value", "pXVfQS", "(Z)V", "oXxpXY", "ekiPo", "Lcom/paytmbank/walletnew/TfJvu4q;", "Lcom/paytmbank/walletnew/walletlibalias/WalletCJRBankDetails;", "bankDetails", "sxFvHXY", "(Lcom/paytmbank/walletnew/TfJvu4q;)V", "dxmdhl6", "c", "message", "aDAs2Wj", "wPmIc", "oBgel", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "bottomSheetDialog", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "bottomSheetBehavior", "zQo6G", "(Lcom/google/android/material/bottomsheet/BottomSheetDialog;Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)V", "Lcom/google/android/material/textfield/TextInputLayout;", "tilAccountNumber", "yhZm6", "(Lcom/google/android/material/textfield/TextInputLayout;Lcom/google/android/material/bottomsheet/BottomSheetDialog;)V", "dialog", "tGEOvI2", "(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;Lcom/google/android/material/bottomsheet/BottomSheetDialog;)V", "catQJwg", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onCreate", "(Landroid/os/Bundle;)V", "v", "onClick", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "volleyError", "uvpAZ", "b", "w", "p", "f", "h", "branchAddress", "jwHWK", "", "response", "mbqfW", "(Ljava/lang/Object;)V", "onDestroyView", "onDestroy", AddMoneyConstants.THIRD_PARTY_ERROR, "wtGiK9b", "isPassword", "njNibPNp", "Lcom/google/android/material/textfield/TextInputLayout;", "mTilP2bAccountNumber", "vo5p9AUA", "mTilp2bIfsCode", "gmzPK", "mTilP2bAccountHolderName", "Landroid/widget/EditText;", "zYD7SXW6", "Landroid/widget/EditText;", "mP2bAccountNumber", "xINpNt2d", "mP2bAccountHolderName", "fdmP9GD", "mEtP2bIfscCode", "Landroid/widget/ImageView;", "vskcqLTQ", "Landroid/widget/ImageView;", "mIvIfscVerified", "Landroid/widget/RelativeLayout;", "pz7TsV", "Landroid/widget/RelativeLayout;", "mlytP2bIfscCode", "Landroid/widget/TextView;", "dNE3s", "Landroid/widget/TextView;", "mTvP2bFindIfsc", "i2VlO", "Ljava/lang/String;", "mIfscCode", "zigsCJW", "mBankName", "ca3iT", "mBranchAddress", "bBHqyf", "Z", "isIFSCVerified", "xnFvJEz", "I", "FLAG_BENEFICIARY_LIST_SCREEN", "cOkM2", "FLAG_ENTER_ACCOUNT_DETAIL_SCREEN", "sRtu3PUY", "FLAG_ADD_ACCOUNT_DETAILS", "ytgMq", "CURRENT_SCREEN", "lw3QOa", "mBtnProceed", "", "qLTwSRg", "Ljava/lang/Double;", "mAmount", "kEFka3", "mInterest", "nhkrxQ", "mInterestAmount", "gzG2nSGx", "mNetPayableAmount", "Lcom/paytmbank/walletnew/O4dWSEah;", "aunfN", "Lcom/paytmbank/walletnew/O4dWSEah;", "mPresenter", "Lcom/airbnb/lottie/LottieAnimationView;", "lxTJQA", "Lcom/airbnb/lottie/LottieAnimationView;", "loadingView", "c7YX1WU9", "mAccountNumber", "unpHX", "mAccountHolderName", "Lcom/paytmbank/walletnew/CiTWua;", "jac3rpKK", "Lcom/paytmbank/walletnew/CiTWua;", "mListener", "egwiL", "Ljava/lang/Boolean;", "mIsFromAddAccountDetailsViaBeneficiary", "hPPIn", "mIsBeneficiarySelected", "tEbMphw", "mRupeePrefix", "vzUOf", "isViaCC", "tsE7SX", "rlLoader", "kotlin.jvm.PlatformType", "rNBr2J6", RkpDetection.RKP_TAG, "Landroid/text/TextWatcher;", "gWHlGdCk", "Landroid/text/TextWatcher;", "getTextWatcherIfsc", "()Landroid/text/TextWatcher;", "setTextWatcherIfsc", "(Landroid/text/TextWatcher;)V", "textWatcherIfsc", "mmRtg", "MY3jR", "AAnYcst", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Q578wLb extends W8ZYB implements View.OnClickListener, EqoNERY {

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public O4dWSEah mPresenter;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public boolean isIFSCVerified;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public String mAccountNumber;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public String mBranchAddress;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public TextView mTvP2bFindIfsc;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public Boolean mIsFromAddAccountDetailsViaBeneficiary;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public EditText mEtP2bIfscCode;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public TextWatcher textWatcherIfsc;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public TextInputLayout mTilP2bAccountHolderName;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public Double mNetPayableAmount;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public boolean mIsBeneficiarySelected;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public String mIfscCode;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public CiTWua mListener;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public Double mInterest;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public TextView mBtnProceed;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public LottieAnimationView loadingView;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public Double mInterestAmount;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public TextInputLayout mTilP2bAccountNumber;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public RelativeLayout mlytP2bIfscCode;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public Double mAmount;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public final String TAG;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public String mRupeePrefix;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public RelativeLayout rlLoader;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public String mAccountHolderName;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public TextInputLayout mTilp2bIfsCode;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public ImageView mIvIfscVerified;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public Boolean isViaCC;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public EditText mP2bAccountHolderName;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public EditText mP2bAccountNumber;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public String mBankName;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final int FLAG_BENEFICIARY_LIST_SCREEN = 1;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final int FLAG_ENTER_ACCOUNT_DETAIL_SCREEN = 2;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final int FLAG_ADD_ACCOUNT_DETAILS = 3;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public int CURRENT_SCREEN = 2;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements InputFilter {
        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned dest, int i12, int i13) {
            Intrinsics.checkNotNullParameter(charSequence, "charSequence");
            Intrinsics.checkNotNullParameter(dest, "dest");
            StringBuilder sb2 = new StringBuilder();
            for (int i14 = 0; i14 < i11; i14++) {
                char cCharAt = charSequence.charAt(i14);
                if (Character.isDigit(cCharAt)) {
                    sb2.append(cCharAt);
                }
            }
            if (sb2.length() == i11 - i10) {
                return null;
            }
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements TextWatcher {
        public GU39Hcg() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
            TextInputLayout textInputLayout = Q578wLb.this.mTilP2bAccountHolderName;
            if (textInputLayout != null) {
                textInputLayout.setError(null);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements TextView.OnEditorActionListener {
        public final /* synthetic */ TextInputLayout aXYSYCVY;
        public final /* synthetic */ BottomSheetDialog eLbhX59K;

        public HicDZW(TextInputLayout textInputLayout, BottomSheetDialog bottomSheetDialog) {
            this.aXYSYCVY = textInputLayout;
            this.eLbhX59K = bottomSheetDialog;
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v10, int i10, KeyEvent keyEvent) {
            Intrinsics.checkNotNullParameter(v10, "v");
            if (i10 != 6) {
                return false;
            }
            Q578wLb.this.yhZm6(this.aXYSYCVY, this.eLbhX59K);
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH implements TextWatcher {
        public final /* synthetic */ TextInputLayout njNibPNp;

        public JQAVH(TextInputLayout textInputLayout) {
            this.njNibPNp = textInputLayout;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
            this.njNibPNp.setError(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends BottomSheetBehavior.W7Cnq5 {
        public final /* synthetic */ BottomSheetBehavior aXYSYCVY;
        public final /* synthetic */ BottomSheetDialog eLbhX59K;

        public LNd998w(BottomSheetBehavior bottomSheetBehavior, BottomSheetDialog bottomSheetDialog) {
            this.aXYSYCVY = bottomSheetBehavior;
            this.eLbhX59K = bottomSheetDialog;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onSlide(View bottomSheet, float f10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            Q578wLb.this.tGEOvI2(this.aXYSYCVY, this.eLbhX59K);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onStateChanged(View bottomSheet, int i10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI implements TextWatcher {
        public Lx1jI() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            Intrinsics.checkNotNullParameter(editable, "editable");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(charSequence, "charSequence");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(charSequence, "charSequence");
            if (charSequence.length() == 0) {
                Q578wLb.this.wPmIc();
                return;
            }
            if (charSequence.length() == 11) {
                if (Q578wLb.this.isIFSCVerified) {
                    return;
                }
                O4dWSEah o4dWSEah = Q578wLb.this.mPresenter;
                Intrinsics.checkNotNull(o4dWSEah);
                EditText editText = Q578wLb.this.mEtP2bIfscCode;
                o4dWSEah.sMxPLer(String.valueOf(editText != null ? editText.getText() : null));
                return;
            }
            Q578wLb.this.isIFSCVerified = false;
            ImageView imageView = Q578wLb.this.mIvIfscVerified;
            if (imageView != null) {
                imageView.setVisibility(4);
            }
            TextView textView = Q578wLb.this.mTvP2bFindIfsc;
            if (textView != null) {
                textView.setTextColor(Q578wLb.this.getResources().getColor(GOEop.p2b_blue));
            }
            TextView textView2 = Q578wLb.this.mTvP2bFindIfsc;
            if (textView2 != null) {
                textView2.setText(Q578wLb.this.getString(KOcix7AQ.p2b_verify_ifsc));
            }
            TextInputLayout textInputLayout = Q578wLb.this.mTilp2bIfsCode;
            if (textInputLayout != null) {
                textInputLayout.setError(null);
            }
        }
    }

    /* JADX INFO: renamed from: com.paytmbank.walletnew.Q578wLb$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Q578wLb eszJ2B0a(double d10, double d11, double d12, double d13, boolean z10, boolean z11) {
            Q578wLb q578wLb = new Q578wLb();
            Bundle bundle = new Bundle();
            bundle.putDouble(DbVfpSJ.eszJ2B0a, d10);
            bundle.putDouble(DbVfpSJ.zDWsfFRp, d12);
            bundle.putDouble(DbVfpSJ.aXYSYCVY, d11);
            bundle.putDouble(DbVfpSJ.eLbhX59K, d13);
            bundle.putBoolean(DbVfpSJ.oZ7qYn, z10);
            bundle.putBoolean(DbVfpSJ.rjljd6i, z11);
            q578wLb.setArguments(bundle);
            return q578wLb;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements DialogInterface.OnKeyListener {
        public final /* synthetic */ BottomSheetDialog gmzPK;
        public final /* synthetic */ BottomSheetBehavior vo5p9AUA;

        public N1vNRFSd(BottomSheetBehavior bottomSheetBehavior, BottomSheetDialog bottomSheetDialog) {
            this.vo5p9AUA = bottomSheetBehavior;
            this.gmzPK = bottomSheetDialog;
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialog, int i10, KeyEvent event) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            Intrinsics.checkNotNullParameter(event, "event");
            if (i10 != 4 || event.getAction() != 1) {
                return false;
            }
            Q578wLb.this.tGEOvI2(this.vo5p9AUA, this.gmzPK);
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements DialogInterface.OnDismissListener {
        public final /* synthetic */ BottomSheetDialog gmzPK;
        public final /* synthetic */ BottomSheetBehavior vo5p9AUA;

        public RFQ3AA8(BottomSheetBehavior bottomSheetBehavior, BottomSheetDialog bottomSheetDialog) {
            this.vo5p9AUA = bottomSheetBehavior;
            this.gmzPK = bottomSheetDialog;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            Q578wLb.this.tGEOvI2(this.vo5p9AUA, this.gmzPK);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements TextWatcher {
        public W7Cnq5() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
            TextInputLayout textInputLayout = Q578wLb.this.mTilP2bAccountNumber;
            if (textInputLayout != null) {
                textInputLayout.setError(null);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements TextView.OnEditorActionListener {
        public XbU7b() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v10, int i10, KeyEvent keyEvent) {
            Intrinsics.checkNotNullParameter(v10, "v");
            if (i10 != 5) {
                return false;
            }
            Q578wLb.this.fNlKEW8();
            return true;
        }
    }

    public Q578wLb() {
        Double dValueOf = Double.valueOf(0.0d);
        this.mAmount = dValueOf;
        this.mInterest = dValueOf;
        this.mInterestAmount = dValueOf;
        this.mNetPayableAmount = dValueOf;
        Boolean bool = Boolean.FALSE;
        this.mIsFromAddAccountDetailsViaBeneficiary = bool;
        this.isViaCC = bool;
        this.TAG = Q578wLb.class.getSimpleName();
        this.textWatcherIfsc = new Lx1jI();
    }

    private final void a(View view) {
        this.loadingView = (LottieAnimationView) view.findViewById(IN53Wicu.lav_progress);
        this.mTilP2bAccountNumber = (TextInputLayout) view.findViewById(IN53Wicu.til_p2b_account_number);
        this.mP2bAccountNumber = (EditText) view.findViewById(IN53Wicu.tv_acc_no);
        this.mlytP2bIfscCode = (RelativeLayout) view.findViewById(IN53Wicu.lyt_p2b_ifsc_code);
        this.mTilp2bIfsCode = (TextInputLayout) view.findViewById(IN53Wicu.til_p2b_ifsc_code);
        this.mEtP2bIfscCode = (EditText) view.findViewById(IN53Wicu.et_p2b_ifsc_code);
        this.mIvIfscVerified = (ImageView) view.findViewById(IN53Wicu.iv_ifsc_verify);
        this.mTvP2bFindIfsc = (TextView) view.findViewById(IN53Wicu.tv_p2b_ifsc_code_state);
        this.mP2bAccountHolderName = (EditText) view.findViewById(IN53Wicu.edit_p2b_account_holder_name);
        this.mTilP2bAccountHolderName = (TextInputLayout) view.findViewById(IN53Wicu.til_p2b_account_name);
        TextView textView = (TextView) view.findViewById(IN53Wicu.btn_proceed);
        this.mBtnProceed = textView;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        TextView textView2 = this.mTvP2bFindIfsc;
        if (textView2 != null) {
            textView2.setOnClickListener(this);
        }
        EditText editText = this.mP2bAccountHolderName;
        if (editText != null) {
            editText.setImeOptions(5);
        }
        this.rlLoader = (RelativeLayout) view.findViewById(IN53Wicu.rl_loader);
        EditText editText2 = this.mP2bAccountHolderName;
        if (editText2 != null) {
            editText2.setOnEditorActionListener(new XbU7b());
        }
        oXxpXY();
        EditText editText3 = this.mP2bAccountNumber;
        if (editText3 != null) {
            editText3.requestFocus();
        }
        CLofV.yxejkub(this.mP2bAccountNumber, getActivity());
    }

    public static final void nZA6mbkU(Q578wLb q578wLb, TextInputLayout textInputLayout, BottomSheetDialog bottomSheetDialog, View view) {
        q578wLb.yhZm6(textInputLayout, bottomSheetDialog);
    }

    public static final void ncaY0ovd(Q578wLb q578wLb, EditText editText, BottomSheetBehavior bottomSheetBehavior, BottomSheetDialog bottomSheetDialog, View view) {
        FragmentActivity activity;
        View currentFocus;
        CLofV.qLLw0g(q578wLb.getActivity());
        FragmentActivity activity2 = q578wLb.getActivity();
        if ((activity2 != null ? activity2.getCurrentFocus() : null) != null && (activity = q578wLb.getActivity()) != null && (currentFocus = activity.getCurrentFocus()) != null) {
            currentFocus.clearFocus();
        }
        editText.clearFocus();
        q578wLb.tGEOvI2(bottomSheetBehavior, bottomSheetDialog);
    }

    private final void oTNo2(PBNetworkCustomError volleyError1) {
        if (volleyError1 != null) {
            try {
                if (getActivity() != null) {
                    FragmentActivity activity = getActivity();
                    Boolean boolValueOf = activity != null ? Boolean.valueOf(activity.isFinishing()) : null;
                    Intrinsics.checkNotNull(boolValueOf);
                    if (boolValueOf.booleanValue()) {
                        return;
                    }
                    String message = volleyError1.getMessage();
                    if ((!TextUtils.isEmpty(message) && (StringsKt.equals(message, "410", true) || StringsKt.equals(message, "401", true))) || StringsKt.equals(message, "403", true)) {
                        CiTWua ciTWua = this.mListener;
                        if (ciTWua != null) {
                            ciTWua.onSessionTimeOut();
                            return;
                        }
                        return;
                    }
                    P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
                    PBNetworkError error = companion.getP2bInteractionListener().getError(getActivity(), volleyError1);
                    if (error != null && !TextUtils.isEmpty(error.getTitle()) && !TextUtils.isEmpty(error.getMessage())) {
                        aDAs2Wj(error.getMessage());
                    } else if (message == null || !StringsKt.equals(message, "parsing_error", true)) {
                        aDAs2Wj(getString(KOcix7AQ.p2b_network_error_message));
                    } else {
                        PBNetworkError dataDisplayError = companion.getP2bInteractionListener().getDataDisplayError(getActivity(), volleyError1.getUrl());
                        aDAs2Wj(dataDisplayError != null ? dataDisplayError.getMessage() : null);
                    }
                    companion.getP2bInteractionListener().reportError(getActivity(), volleyError1, p497q7.SFMiYa.WALLET_ERROR_MAIL);
                }
            } catch (Resources.NotFoundException | Exception unused) {
            }
        }
    }

    public final void aDAs2Wj(String message) {
        ViewParent parent;
        TextInputLayout textInputLayout = this.mTilp2bIfsCode;
        if (textInputLayout != null) {
            textInputLayout.setError(message);
        }
        EditText editText = this.mEtP2bIfscCode;
        if (editText != null && (parent = editText.getParent()) != null) {
            EditText editText2 = this.mEtP2bIfscCode;
            parent.requestChildFocus(editText2, editText2);
        }
        EditText editText3 = this.mEtP2bIfscCode;
        if (editText3 != null) {
            editText3.requestFocus();
        }
    }

    @Override // com.paytmbank.walletnew.EqoNERY
    public void b() {
        TextView textView = this.mBtnProceed;
        if (textView != null) {
            textView.setVisibility(0);
        }
        RelativeLayout relativeLayout = this.rlLoader;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        CLofV.bsO5Vo(this.loadingView);
        c(true);
    }

    public final void c(boolean value) {
        TextView textView = this.mBtnProceed;
        if (textView != null) {
            textView.setVisibility(0);
        }
        RelativeLayout relativeLayout = this.rlLoader;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        TextView textView2 = this.mBtnProceed;
        if (textView2 != null) {
            textView2.setEnabled(value);
        }
    }

    public final void catQJwg() {
        CLofV.qLLw0g(getActivity());
        b(false);
        CiTWua ciTWua = this.mListener;
        if (ciTWua != null) {
            ciTWua.saveBeneficiaryDetails(this.mAccountNumber, this.mAccountHolderName, this.mIfscCode, false, this.mBankName, this.mBranchAddress);
        }
        CiTWua ciTWua2 = this.mListener;
        if (ciTWua2 != null) {
            ciTWua2.addTransferSummaryFragment(false);
        }
    }

    public final void dxmdhl6() {
        ImageView imageView = this.mIvIfscVerified;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        EditText editText = this.mEtP2bIfscCode;
        if (editText != null) {
            editText.setText(this.mIfscCode);
        }
        TextView textView = this.mTvP2bFindIfsc;
        if (textView != null) {
            textView.setText(getResources().getString(KOcix7AQ.p2b_verified_ifsc));
        }
        TextView textView2 = this.mTvP2bFindIfsc;
        if (textView2 != null) {
            textView2.setTextColor(getResources().getColor(GOEop.p2b_ifsc_verified_color));
        }
        TextInputLayout textInputLayout = this.mTilP2bAccountNumber;
        if (textInputLayout != null) {
            textInputLayout.setError(null);
        }
        TextInputLayout textInputLayout2 = this.mTilp2bIfsCode;
        if (textInputLayout2 != null) {
            textInputLayout2.setError(null);
        }
    }

    public final void ekiPo() {
        TextView textView = this.mTvP2bFindIfsc;
        if (StringsKt.equals(String.valueOf(textView != null ? textView.getText() : null), getResources().getString(KOcix7AQ.p2b_verify_ifsc), true)) {
            O4dWSEah o4dWSEah = this.mPresenter;
            Intrinsics.checkNotNull(o4dWSEah);
            EditText editText = this.mEtP2bIfscCode;
            o4dWSEah.sMxPLer(String.valueOf(editText != null ? editText.getText() : null));
            return;
        }
        TextView textView2 = this.mTvP2bFindIfsc;
        if (StringsKt.equals(String.valueOf(textView2 != null ? textView2.getText() : null), getResources().getString(KOcix7AQ.p2b_find_ifsc), true)) {
            this.mBankName = "";
            this.mBranchAddress = "";
            Intent intentforAJRIfscActivity = P2bListenerProvider.INSTANCE.getP2bInteractionListener().getIntentforAJRIfscActivity(getActivity());
            if (intentforAJRIfscActivity != null) {
                startActivityForResult(intentforAJRIfscActivity, 106);
            }
        }
    }

    @Override // com.paytmbank.walletnew.EqoNERY
    public void f() {
        ViewParent parent;
        TextInputLayout textInputLayout = this.mTilp2bIfsCode;
        if (textInputLayout != null) {
            textInputLayout.setError(getString(KOcix7AQ.p2b_ifsc_incorrect_error));
        }
        EditText editText = this.mEtP2bIfscCode;
        if (editText != null && (parent = editText.getParent()) != null) {
            EditText editText2 = this.mEtP2bIfscCode;
            parent.requestChildFocus(editText2, editText2);
        }
        EditText editText3 = this.mEtP2bIfscCode;
        if (editText3 != null) {
            editText3.requestFocus();
        }
        try {
            HashMap map = new HashMap();
            map.put(Ac.RFQ3AA8.GTM_EVENT_WALLET_ERROR_TYPE, Ac.RFQ3AA8.GTM_EVENT_WALLET_ERROR_SEND);
            map.put(Ac.RFQ3AA8.GTM_EVENT_WALLET_ERROR_TEXT, getString(KOcix7AQ.p2b_ifsc_incorrect_error));
            if (getContext() != null) {
                i iVar = i.eszJ2B0a;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                Boolean bool = this.isViaCC;
                Intrinsics.checkNotNull(bool);
                iVar.yxejkub(contextRequireContext, map, bool.booleanValue());
            }
        } catch (Exception unused) {
        }
    }

    public final void fNlKEW8() {
        CLofV.qLLw0g(getActivity());
        int i10 = this.CURRENT_SCREEN;
        if (i10 == this.FLAG_BENEFICIARY_LIST_SCREEN) {
            mEx3H();
        } else if (i10 == this.FLAG_ENTER_ACCOUNT_DETAIL_SCREEN) {
            lF33E();
        } else if (i10 == this.FLAG_ADD_ACCOUNT_DETAILS) {
            k1LND7E1();
        }
    }

    @Override // com.paytmbank.walletnew.EqoNERY
    public void h() {
        ViewParent parent;
        TextInputLayout textInputLayout = this.mTilP2bAccountNumber;
        if (textInputLayout != null) {
            textInputLayout.setError(getString(KOcix7AQ.p2b_paytm_ifsc_check));
        }
        EditText editText = this.mP2bAccountNumber;
        if (editText != null && (parent = editText.getParent()) != null) {
            EditText editText2 = this.mP2bAccountNumber;
            parent.requestChildFocus(editText2, editText2);
        }
        EditText editText3 = this.mP2bAccountNumber;
        if (editText3 != null) {
            editText3.requestFocus();
        }
    }

    @Override // com.paytmbank.walletnew.EqoNERY
    public void jwHWK(String branchAddress) {
        this.mBranchAddress = branchAddress;
        oBgel();
    }

    public final void k1LND7E1() {
        lF33E();
    }

    public final void lF33E() {
        EditText editText;
        EditText editText2;
        EditText editText3;
        TextInputLayout textInputLayout = this.mTilP2bAccountNumber;
        Editable text = null;
        this.mAccountNumber = String.valueOf((textInputLayout == null || (editText3 = textInputLayout.getEditText()) == null) ? null : editText3.getText());
        TextInputLayout textInputLayout2 = this.mTilP2bAccountHolderName;
        this.mAccountHolderName = String.valueOf((textInputLayout2 == null || (editText2 = textInputLayout2.getEditText()) == null) ? null : editText2.getText());
        TextInputLayout textInputLayout3 = this.mTilp2bIfsCode;
        if (textInputLayout3 != null && (editText = textInputLayout3.getEditText()) != null) {
            text = editText.getText();
        }
        this.mIfscCode = String.valueOf(text);
        this.mIsBeneficiarySelected = false;
        O4dWSEah o4dWSEah = this.mPresenter;
        Intrinsics.checkNotNull(o4dWSEah);
        if (o4dWSEah.e(this.mAccountNumber)) {
            O4dWSEah o4dWSEah2 = this.mPresenter;
            Intrinsics.checkNotNull(o4dWSEah2);
            if (o4dWSEah2.mK94T(this.mIfscCode, this.isIFSCVerified, this.mAccountNumber)) {
                O4dWSEah o4dWSEah3 = this.mPresenter;
                Intrinsics.checkNotNull(o4dWSEah3);
                if (o4dWSEah3.c(this.mAccountHolderName)) {
                    Boolean bool = this.isViaCC;
                    Intrinsics.checkNotNull(bool);
                    if (bool.booleanValue()) {
                        i.eszJ2B0a.qLLw0g(getContext(), DbVfpSJ.uTIfLNK0, DbVfpSJ.uYRSwDm, DbVfpSJ.jAM6dcNA, this.mBankName);
                    }
                    if (!TextUtils.isEmpty(this.mBranchAddress)) {
                        oBgel();
                        return;
                    }
                    O4dWSEah o4dWSEah4 = this.mPresenter;
                    Intrinsics.checkNotNull(o4dWSEah4);
                    o4dWSEah4.eImdmIyv(this.mIfscCode, true);
                }
            }
        }
    }

    public final void mEx3H() {
        zHXKq7("Proceed from BeneficiaryList clicked");
    }

    @Override // com.paytmbank.walletnew.EqoNERY
    public void mbqfW(Object response) {
        if (getActivity() == null || requireActivity().isFinishing()) {
            return;
        }
        sxFvHXY((TfJvu4q) response);
    }

    public final void oBgel() {
        if (getContext() == null) {
            return;
        }
        View viewInflate = getLayoutInflater().inflate(UpCEL.p2b_reenter_bank_account, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext(), G3aFYR0.p2bAppBottomSheetDialogTheme);
        bottomSheetDialog.setContentView(viewInflate);
        Object parent = viewInflate.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
        zQo6G(bottomSheetDialog, bottomSheetBehaviorFrom);
        b(true);
        View viewFindViewById = viewInflate.findViewById(IN53Wicu.edit_p2b_account_number);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        final EditText editText = (EditText) viewFindViewById;
        String str = this.mAccountNumber;
        Intrinsics.checkNotNull(str);
        int length = str.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = Intrinsics.compare((int) str.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                } else {
                    length--;
                }
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        if (new Regex("[0123456789]").replace(str.subSequence(i10, length + 1).toString(), "").length() == 0) {
            editText.setInputType(2);
        } else {
            editText.setInputType(129);
        }
        int i11 = IN53Wicu.cross_iv;
        viewInflate.findViewById(i11).setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.ZEKVV
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Q578wLb.ncaY0ovd(this.njNibPNp, editText, bottomSheetBehaviorFrom, bottomSheetDialog, view);
            }
        });
        View viewFindViewById2 = viewInflate.findViewById(IN53Wicu.name_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = viewInflate.findViewById(IN53Wicu.bank_name_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        View viewFindViewById4 = viewInflate.findViewById(IN53Wicu.bank_ifsc_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        View viewFindViewById5 = viewInflate.findViewById(i11);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById5;
        imageView.setColorFilter(imageView.getContext().getColor(GOEop.icon_dark_high_emphasis), PorterDuff.Mode.SRC_IN);
        ((TextView) viewFindViewById2).setText(this.mAccountHolderName);
        ((TextView) viewFindViewById4).setText(getString(KOcix7AQ.p2b_ifsc_code_with_value, this.mIfscCode));
        ((TextView) viewFindViewById3).setText(this.mBranchAddress);
        View viewFindViewById6 = viewInflate.findViewById(IN53Wicu.float_p2b_account_number);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        final TextInputLayout textInputLayout = (TextInputLayout) viewFindViewById6;
        editText.requestFocus();
        CLofV.yxejkub(editText, getActivity());
        textInputLayout.setVisibility(0);
        editText.setOnEditorActionListener(new HicDZW(textInputLayout, bottomSheetDialog));
        editText.addTextChangedListener(new JQAVH(textInputLayout));
        viewInflate.findViewById(IN53Wicu.w_custom_dialog_btn_positive).setOnClickListener(new View.OnClickListener() { // from class: com.paytmbank.walletnew.W9gcuLk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Q578wLb.nZA6mbkU(this.njNibPNp, textInputLayout, bottomSheetDialog, view);
            }
        });
    }

    public final void oXxpXY() {
        EditText editText = this.mEtP2bIfscCode;
        if (editText != null) {
            editText.addTextChangedListener(this.textWatcherIfsc);
        }
        EditText editText2 = this.mP2bAccountNumber;
        Intrinsics.checkNotNull(editText2);
        editText2.setFilters(new InputFilter[]{new AAnYcst()});
        EditText editText3 = this.mP2bAccountNumber;
        if (editText3 != null) {
            editText3.addTextChangedListener(new W7Cnq5());
        }
        EditText editText4 = this.mP2bAccountHolderName;
        if (editText4 != null) {
            editText4.addTextChangedListener(new GU39Hcg());
        }
        TextView textView = this.mTvP2bFindIfsc;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        O4dWSEah o4dWSEah = this.mPresenter;
        Intrinsics.checkNotNull(o4dWSEah);
        if (o4dWSEah.b()) {
            a();
        }
        y2LsG(this.FLAG_ENTER_ACCOUNT_DETAIL_SCREEN);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode != 106 || data == null) {
            return;
        }
        this.mIfscCode = data.getStringExtra("intent_extra_ifsc_code");
        this.mBankName = data.getStringExtra("intent_extra_bank_name");
        if (TextUtils.isEmpty(this.mIfscCode)) {
            return;
        }
        this.isIFSCVerified = true;
        dxmdhl6();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof CiTWua) {
            this.mListener = (CiTWua) context;
        }
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            this.mAmount = arguments != null ? Double.valueOf(arguments.getDouble(DbVfpSJ.eszJ2B0a)) : null;
            Bundle arguments2 = getArguments();
            this.mInterest = arguments2 != null ? Double.valueOf(arguments2.getDouble(DbVfpSJ.zDWsfFRp)) : null;
            Bundle arguments3 = getArguments();
            this.mInterestAmount = arguments3 != null ? Double.valueOf(arguments3.getDouble(DbVfpSJ.aXYSYCVY)) : null;
            Bundle arguments4 = getArguments();
            this.mNetPayableAmount = arguments4 != null ? Double.valueOf(arguments4.getDouble(DbVfpSJ.eLbhX59K)) : null;
            Bundle arguments5 = getArguments();
            this.mIsFromAddAccountDetailsViaBeneficiary = arguments5 != null ? Boolean.valueOf(arguments5.getBoolean(DbVfpSJ.oZ7qYn)) : null;
            Bundle arguments6 = getArguments();
            this.isViaCC = arguments6 != null ? Boolean.valueOf(arguments6.getBoolean(DbVfpSJ.rjljd6i)) : null;
        }
        this.mRupeePrefix = getString(KOcix7AQ.p2b_rupee_prefix);
        if (getContext() != null) {
            com.paytmbank.walletnew.p2b.data.source.MY3jR.C1292MY3jR c1292MY3jR = com.paytmbank.walletnew.p2b.data.source.MY3jR.zDWsfFRp;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            com.paytmbank.walletnew.p2b.data.source.MY3jR mY3jREszJ2B0a = c1292MY3jR.eszJ2B0a(contextRequireContext);
            Boolean bool = this.mIsFromAddAccountDetailsViaBeneficiary;
            Intrinsics.checkNotNull(bool);
            boolean zBooleanValue = bool.booleanValue();
            String TAG = this.TAG;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            C5n1dZn c5n1dZn = new C5n1dZn(this, mY3jREszJ2B0a, zBooleanValue, TAG);
            this.mPresenter = c5n1dZn;
            Intrinsics.checkNotNull(c5n1dZn);
            c5n1dZn.start();
        }
        Boolean bool2 = this.isViaCC;
        Intrinsics.checkNotNull(bool2);
        if (bool2.booleanValue()) {
            i.eszJ2B0a.qLLw0g(getContext(), DbVfpSJ.oyaOvpOs, null, null, null);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        int id2 = v10.getId();
        if (id2 == IN53Wicu.btn_proceed) {
            fNlKEW8();
        } else if (id2 == IN53Wicu.tv_p2b_ifsc_code_state) {
            ekiPo();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(UpCEL.p2b_layout_enter_bank_details, container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        a(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        O4dWSEah o4dWSEah = this.mPresenter;
        if (o4dWSEah != null) {
            Intrinsics.checkNotNull(o4dWSEah);
            o4dWSEah.destroy();
        }
        CLofV.qLLw0g(getActivity());
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (getActivity() == null || !isAdded()) {
            return;
        }
        CLofV.qLLw0g(getActivity());
    }

    @Override // com.paytmbank.walletnew.EqoNERY
    public void p() {
        ViewParent parent;
        TextInputLayout textInputLayout = this.mTilP2bAccountHolderName;
        if (textInputLayout != null) {
            textInputLayout.setError(getString(KOcix7AQ.p2b_account_holder_name_incorrect_error));
        }
        EditText editText = this.mP2bAccountHolderName;
        if (editText != null && (parent = editText.getParent()) != null) {
            EditText editText2 = this.mP2bAccountHolderName;
            parent.requestChildFocus(editText2, editText2);
        }
        EditText editText3 = this.mP2bAccountHolderName;
        if (editText3 != null) {
            editText3.requestFocus();
        }
        try {
            HashMap map = new HashMap();
            map.put(Ac.RFQ3AA8.GTM_EVENT_WALLET_ERROR_TYPE, Ac.RFQ3AA8.GTM_EVENT_WALLET_ERROR_SEND);
            map.put(Ac.RFQ3AA8.GTM_EVENT_WALLET_ERROR_TEXT, getString(KOcix7AQ.p2b_account_holder_name_incorrect_error));
            if (getContext() != null) {
                i iVar = i.eszJ2B0a;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                Boolean bool = this.isViaCC;
                Intrinsics.checkNotNull(bool);
                iVar.yxejkub(contextRequireContext, map, bool.booleanValue());
            }
        } catch (Exception unused) {
        }
    }

    public final void pXVfQS(boolean value) {
        TextInputLayout textInputLayout = this.mTilP2bAccountNumber;
        if (textInputLayout != null) {
            textInputLayout.requestFocus();
        }
        EditText editText = this.mP2bAccountNumber;
        if (editText != null) {
            editText.requestFocus();
        }
        CLofV.yxejkub(this.mP2bAccountNumber, getActivity());
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void sxFvHXY(TfJvu4q bankDetails) {
        ViewParent parent;
        String strB;
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            Boolean boolValueOf = activity != null ? Boolean.valueOf(activity.isFinishing()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                return;
            }
            if ((bankDetails != null ? bankDetails.b() : null) != null) {
                Boolean boolValueOf2 = (bankDetails == null || (strB = bankDetails.b()) == null) ? null : Boolean.valueOf(StringsKt.equals(strB, "SUCCESS", true));
                Intrinsics.checkNotNull(boolValueOf2);
                if (boolValueOf2.booleanValue()) {
                    if ((bankDetails != null ? bankDetails.a() : null) != null) {
                        this.isIFSCVerified = true;
                        CJRBankDetailsResponse cJRBankDetailsResponseA = bankDetails.a();
                        Intrinsics.checkNotNullExpressionValue(cJRBankDetailsResponseA, "getResponse(...)");
                        try {
                            Boolean bool = this.isViaCC;
                            Intrinsics.checkNotNull(bool);
                            if (!bool.booleanValue()) {
                                P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
                                companion.getP2bInteractionListener().sendCustomEventScreenWithMap(Ac.RFQ3AA8.GTM_KEY_CONTINUE_IFSC_CLICKED, Ac.RFQ3AA8.GTM_KEY_SCREEN_BOTTOM_NAV, Ac.RFQ3AA8.GTM_KEY_CONTINUE_IFSC_TYPE, Ac.RFQ3AA8.GTM_KEY_CONTINUE_IFSC_TYPE_MANUAL, companion.getP2bInteractionListener().getStringfromGTM(AddMoneyGTMConstants.AM_VERTICAL_NAME, "wallet"), getActivity());
                            }
                        } catch (Exception unused) {
                        }
                        if (!TextUtils.isEmpty(cJRBankDetailsResponseA.getIfscCode())) {
                            this.mIfscCode = cJRBankDetailsResponseA.getIfscCode();
                        }
                        if (!TextUtils.isEmpty(cJRBankDetailsResponseA.getBankName())) {
                            this.mBankName = cJRBankDetailsResponseA.getBankName();
                        }
                        if (!TextUtils.isEmpty(cJRBankDetailsResponseA.getmBranchAddress())) {
                            String str = cJRBankDetailsResponseA.getmBranchAddress();
                            Integer numValueOf = str != null ? Integer.valueOf(str.length()) : null;
                            Intrinsics.checkNotNull(numValueOf);
                            this.mBranchAddress = numValueOf.intValue() >= 2 ? cJRBankDetailsResponseA.getmBranchAddress() : cJRBankDetailsResponseA.getBranch();
                        }
                        EditText editText = this.mP2bAccountHolderName;
                        if (editText != null) {
                            editText.requestFocus();
                        }
                        dxmdhl6();
                        return;
                    }
                }
            }
            TextView textView = this.mTvP2bFindIfsc;
            if (textView != null) {
                textView.setTextColor(getResources().getColor(GOEop.p2b_blue));
            }
            TextView textView2 = this.mTvP2bFindIfsc;
            if (textView2 != null) {
                textView2.setText(getString(KOcix7AQ.p2b_find_ifsc));
            }
            TextInputLayout textInputLayout = this.mTilp2bIfsCode;
            if (textInputLayout != null) {
                textInputLayout.setError(bankDetails != null ? bankDetails.c() : null);
            }
            EditText editText2 = this.mEtP2bIfscCode;
            if (editText2 != null && (parent = editText2.getParent()) != null) {
                EditText editText3 = this.mEtP2bIfscCode;
                parent.requestChildFocus(editText3, editText3);
            }
            EditText editText4 = this.mEtP2bIfscCode;
            if (editText4 != null) {
                editText4.requestFocus();
            }
        }
    }

    public final void tGEOvI2(BottomSheetBehavior bottomSheetBehavior, BottomSheetDialog dialog) {
        bottomSheetBehavior.setState(4);
        b(false);
        CLofV.qLLw0g(getActivity());
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    @Override // com.paytmbank.walletnew.EqoNERY
    public void uvpAZ(PBNetworkCustomError volleyError) {
        if (getActivity() == null || requireActivity().isFinishing()) {
            return;
        }
        ImageView imageView = this.mIvIfscVerified;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
        this.isIFSCVerified = false;
        TextView textView = this.mTvP2bFindIfsc;
        if (textView != null) {
            textView.setTextColor(getResources().getColor(GOEop.p2b_blue));
        }
        TextView textView2 = this.mTvP2bFindIfsc;
        if (textView2 != null) {
            textView2.setText(getString(KOcix7AQ.p2b_find_ifsc));
        }
        oTNo2(volleyError);
    }

    @Override // com.paytmbank.walletnew.EqoNERY
    public void w() {
        ViewParent parent;
        String string = getString(KOcix7AQ.p2b_account_number_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        EditText editText = this.mP2bAccountNumber;
        if (TextUtils.isEmpty(editText != null ? editText.getText() : null)) {
            string = getString(KOcix7AQ.p2b_empty_account_number);
        }
        TextInputLayout textInputLayout = this.mTilP2bAccountNumber;
        if (textInputLayout != null) {
            textInputLayout.setError(string);
        }
        EditText editText2 = this.mP2bAccountNumber;
        if (editText2 != null && (parent = editText2.getParent()) != null) {
            EditText editText3 = this.mP2bAccountNumber;
            parent.requestChildFocus(editText3, editText3);
        }
        EditText editText4 = this.mP2bAccountNumber;
        if (editText4 != null) {
            editText4.requestFocus();
        }
        try {
            HashMap map = new HashMap();
            map.put(Ac.RFQ3AA8.GTM_EVENT_WALLET_ERROR_TYPE, Ac.RFQ3AA8.GTM_EVENT_WALLET_ERROR_SEND);
            map.put(Ac.RFQ3AA8.GTM_EVENT_WALLET_ERROR_TEXT, string);
            if (getContext() != null) {
                i iVar = i.eszJ2B0a;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                Boolean bool = this.isViaCC;
                Intrinsics.checkNotNull(bool);
                iVar.yxejkub(contextRequireContext, map, bool.booleanValue());
            }
        } catch (Exception unused) {
        }
    }

    public final void wPmIc() {
        this.isIFSCVerified = false;
        this.mBankName = "";
        this.mBranchAddress = "";
        TextView textView = this.mTvP2bFindIfsc;
        if (textView != null) {
            textView.setTextColor(getResources().getColor(GOEop.p2b_blue));
        }
        ImageView imageView = this.mIvIfscVerified;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
        TextView textView2 = this.mTvP2bFindIfsc;
        if (textView2 != null) {
            textView2.setText(getString(KOcix7AQ.p2b_find_ifsc));
        }
    }

    @Override // com.paytmbank.walletnew.EqoNERY
    public void wtGiK9b(PBNetworkCustomError error) {
        if (error == null) {
            jwHWK(null);
            return;
        }
        String strValueOf = String.valueOf(error.getStatusCode());
        Intrinsics.checkNotNullExpressionValue(strValueOf, "valueOf(...)");
        if (!StringsKt.equals("401", strValueOf, true) && !StringsKt.equals("403", strValueOf, true) && !StringsKt.equals("410", strValueOf, true)) {
            jwHWK(null);
            return;
        }
        CiTWua ciTWua = this.mListener;
        if (ciTWua != null) {
            ciTWua.onSessionTimeOut();
        }
    }

    public final void y2LsG(int flag) {
        CLofV.qLLw0g(getActivity());
        if (flag == this.FLAG_BENEFICIARY_LIST_SCREEN) {
            pXVfQS(false);
        } else if (flag == this.FLAG_ADD_ACCOUNT_DETAILS || flag == this.FLAG_ENTER_ACCOUNT_DETAIL_SCREEN) {
            pXVfQS(true);
        }
    }

    public final void yhZm6(TextInputLayout tilAccountNumber, BottomSheetDialog bottomSheetDialog) {
        O4dWSEah o4dWSEah = this.mPresenter;
        Intrinsics.checkNotNull(o4dWSEah);
        EditText editText = tilAccountNumber.getEditText();
        if (!o4dWSEah.a(String.valueOf(editText != null ? editText.getText() : null))) {
            EditText editText2 = tilAccountNumber.getEditText();
            if (TextUtils.isEmpty(String.valueOf(editText2 != null ? editText2.getText() : null))) {
                tilAccountNumber.setError(getString(KOcix7AQ.p2b_reenter_account_empty));
            } else {
                tilAccountNumber.setError(getString(KOcix7AQ.p2b_reenter_valid_account_number));
            }
            tilAccountNumber.setErrorEnabled(true);
            return;
        }
        O4dWSEah o4dWSEah2 = this.mPresenter;
        Intrinsics.checkNotNull(o4dWSEah2);
        String str = this.mAccountNumber;
        EditText editText3 = tilAccountNumber.getEditText();
        if (o4dWSEah2.a(str, String.valueOf(editText3 != null ? editText3.getText() : null))) {
            bottomSheetDialog.dismiss();
            catQJwg();
        } else {
            tilAccountNumber.setError(getString(KOcix7AQ.p2b_confirm_account_incorrect_error));
            tilAccountNumber.setErrorEnabled(true);
        }
    }

    public final void zHXKq7(String msg) {
        Toast.makeText(getContext(), msg, 0).show();
    }

    public final void zQo6G(BottomSheetDialog bottomSheetDialog, BottomSheetBehavior bottomSheetBehavior) {
        bottomSheetDialog.setOnDismissListener(new RFQ3AA8(bottomSheetBehavior, bottomSheetDialog));
        bottomSheetBehavior.setBottomSheetCallback(new LNd998w(bottomSheetBehavior, bottomSheetDialog));
        bottomSheetBehavior.setState(3);
        bottomSheetBehavior.setPeekHeight(p497q7.Lx1jI.leZeY(getActivity()));
        bottomSheetDialog.show();
        bottomSheetDialog.setOnKeyListener(new N1vNRFSd(bottomSheetBehavior, bottomSheetDialog));
    }

    public final void b(boolean isPassword) {
        if (isPassword) {
            EditText editText = this.mP2bAccountNumber;
            if (editText != null) {
                editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
                return;
            }
            return;
        }
        EditText editText2 = this.mP2bAccountNumber;
        if (editText2 != null) {
            editText2.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
        }
    }

    @Override // com.paytmbank.walletnew.EqoNERY
    public void a() {
        TextView textView = this.mBtnProceed;
        if (textView != null) {
            textView.setVisibility(8);
        }
        RelativeLayout relativeLayout = this.rlLoader;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        CLofV.mTWLV(this.loadingView);
        c(false);
    }
}
