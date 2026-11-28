package com.paytmbank.contactDiscovery.p2pDiscovery.activities;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import com.paytmbank.contactDiscovery.GU39Hcg;
import com.paytmbank.contactDiscovery.HicDZW;
import com.paytmbank.contactDiscovery.O5Z56VT6;
import com.paytmbank.contactDiscovery.a0;
import com.paytmbank.contactDiscovery.common.PBFastScrollerLinearLayout;
import com.paytmbank.contactDiscovery.contact.communicator.ContactInterface;
import com.paytmbank.contactDiscovery.h;
import com.paytmbank.contactDiscovery.p2pDiscovery.activities.MTExperienceSearchActivityPBContact;
import com.paytmbank.contactDiscovery.widget.PBAlphaNumericSearchView;
import com.paytmbank.walletnew.utilitycommon.common.model.ContactDetail;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.ArrayList;
import java.util.ListIterator;
import java.util.Locale;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p072c8.AL02fFI;
import p072c8.AjKBk;
import p072c8.CWlPQz9u;
import p072c8.Gyx10a;
import p072c8.JQAVH;
import p072c8.KeEzd6Yp;
import p072c8.MTTopViewBean;
import p072c8.NUIvmoc;
import p072c8.PxxW8Q1;
import p072c8.U080F;
import p072c8.XR9Xco;
import p497q7.SFMiYa;
import p497q7.VX4rr;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 .2\u00020\u00012\u00020\u0002:\u0001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0019\u0010\r\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\tJ\u000f\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J#\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\n\u0010\u0017\u001a\u00060\u0015j\u0002`\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010\u0004J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0007H\u0002¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0007H\u0002¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0007H\u0002¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0007H\u0003¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\u0007H\u0002¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0013H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0007H\u0014¢\u0006\u0004\b2\u0010\u0004J\u0019\u00105\u001a\u00020\u00072\b\u00104\u001a\u0004\u0018\u000103H\u0014¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u0013H\u0016¢\u0006\u0004\b8\u0010\u001cJ\u001f\u00109\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0013H\u0016¢\u0006\u0004\b9\u0010:J-\u0010@\u001a\u00020\u00072\u0006\u0010;\u001a\u00020*2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00130<2\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AJ)\u0010D\u001a\u00020\u00072\u0006\u0010;\u001a\u00020*2\u0006\u0010B\u001a\u00020*2\b\u00107\u001a\u0004\u0018\u00010CH\u0015¢\u0006\u0004\bD\u0010ER\u001e\u0010J\u001a\n\u0012\u0004\u0012\u00020G\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010N\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010MR\"\u0010V\u001a\u00020O8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010^\u001a\u00020W8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u001d\u0010b\u001a\u0004\u0018\u00010\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010_\u001a\u0004\b`\u0010a¨\u0006d"}, d2 = {"Lcom/paytmbank/contactDiscovery/p2pDiscovery/activities/MTExperienceSearchActivityPBContact;", "Lcom/paytmbank/contactDiscovery/h;", "Lcom/paytmbank/contactDiscovery/common/PBFastScrollerLinearLayout$MY3jR;", "<init>", "()V", "", "visibility", "", "rVVCuD", "(Z)V", "rpQQ1bZ", "Lcom/paytmbank/walletnew/utilitycommon/common/model/ContactDetail;", "contactDetail", "gWHlGdCk", "(Lcom/paytmbank/walletnew/utilitycommon/common/model/ContactDetail;)V", "show", "b", "k", "vuQglJb", "", SFMiYa.INTENT_QUERY, "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytmbank/contactDiscovery/p2plibalias/P2PIJRDataModel;", TooltipItemAddressModel.TYPE_ITEM, "xDFeab8G", "(Ljava/lang/String;Lnet/one97/paytm/common/entity/IJRDataModel;)Z", "text", "d", "(Ljava/lang/String;)V", "j22Ow9vN", "wF4dOnYr", "s", "fuOP47Cb", "Landroid/content/Context;", "context", "unpHX", "(Landroid/content/Context;)V", "egsKh", "o", "j", "v5dmPkk", "f4bPf", "", "pJRO5", "()I", "Lc8/Gyx10a;", "fdmP9GD", "()Lc8/Gyx10a;", "xINpNt2d", "()Ljava/lang/String;", "onResume", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "data", "c", "fk0tr", "(ZLjava/lang/String;)V", CJRWalletConstants.REQUEST_CODE, "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "njNibPNp", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "bottomSheetBehavior", "Lc8/AL02fFI;", "vo5p9AUA", "Lc8/AL02fFI;", "binding", "Lcom/paytmbank/contactDiscovery/GU39Hcg;", "gmzPK", "Lcom/paytmbank/contactDiscovery/GU39Hcg;", "lMYBjm1Z", "()Lcom/paytmbank/contactDiscovery/GU39Hcg;", "jac3rpKK", "(Lcom/paytmbank/contactDiscovery/GU39Hcg;)V", "mAdapter", "Lcom/paytmbank/contactDiscovery/a0;", "zYD7SXW6", "Lcom/paytmbank/contactDiscovery/a0;", "t6vEnjR", "()Lcom/paytmbank/contactDiscovery/a0;", "tEbMphw", "(Lcom/paytmbank/contactDiscovery/a0;)V", "viewModel", "Lkotlin/Lazy;", "e6J7pX", "()Ljava/lang/Boolean;", "isPrivacyTextVisible", "MY3jR", "contactdiscovery_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MTExperienceSearchActivityPBContact extends h implements PBFastScrollerLinearLayout.MY3jR {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public GU39Hcg mAdapter;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public BottomSheetBehavior bottomSheetBehavior;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public AL02fFI binding;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Lazy isPrivacyTextVisible = LazyKt.lazy(new Function0() { // from class: f8.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MTExperienceSearchActivityPBContact.fUgw8K();
        }
    });

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public a0 viewModel;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends RecyclerView.AXWzg4r {
        public AAnYcst() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i10, i11);
            AL02fFI aL02fFI = MTExperienceSearchActivityPBContact.this.binding;
            AL02fFI aL02fFI2 = null;
            if (aL02fFI == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aL02fFI = null;
            }
            RecyclerView.VI3TfJlk layoutManager = aL02fFI.ca3iT.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int iFindFirstCompletelyVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstCompletelyVisibleItemPosition();
            AL02fFI aL02fFI3 = MTExperienceSearchActivityPBContact.this.binding;
            if (aL02fFI3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aL02fFI3 = null;
            }
            RecyclerView.VI3TfJlk layoutManager2 = aL02fFI3.ca3iT.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int iFindLastCompletelyVisibleItemPosition = ((LinearLayoutManager) layoutManager2).findLastCompletelyVisibleItemPosition();
            ArrayList arrayListRjljd6i = MTExperienceSearchActivityPBContact.this.lMYBjm1Z().rjljd6i();
            AL02fFI aL02fFI4 = MTExperienceSearchActivityPBContact.this.binding;
            if (aL02fFI4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aL02fFI4 = null;
            }
            if (aL02fFI4.xINpNt2d.getVisibility() != 0 || arrayListRjljd6i.isEmpty() || iFindLastCompletelyVisibleItemPosition >= arrayListRjljd6i.size() || iFindFirstCompletelyVisibleItemPosition < 0) {
                return;
            }
            if (i11 > 0) {
                iFindFirstCompletelyVisibleItemPosition = iFindLastCompletelyVisibleItemPosition;
            }
            if (!(arrayListRjljd6i.get(iFindFirstCompletelyVisibleItemPosition) instanceof ContactDetail)) {
                if ((arrayListRjljd6i.get(iFindFirstCompletelyVisibleItemPosition) instanceof XR9Xco) || (arrayListRjljd6i.get(iFindFirstCompletelyVisibleItemPosition) instanceof NUIvmoc) || (arrayListRjljd6i.get(iFindFirstCompletelyVisibleItemPosition) instanceof MTTopViewBean)) {
                    AL02fFI aL02fFI5 = MTExperienceSearchActivityPBContact.this.binding;
                    if (aL02fFI5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        aL02fFI2 = aL02fFI5;
                    }
                    aL02fFI2.xINpNt2d.aXYSYCVY(0);
                    return;
                }
                return;
            }
            Object obj = arrayListRjljd6i.get(iFindFirstCompletelyVisibleItemPosition);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.paytmbank.walletnew.utilitycommon.common.model.ContactDetail");
            String contactName = ((ContactDetail) obj).getContactName();
            if (contactName != null) {
                char cCharAt = contactName.charAt(0);
                MTExperienceSearchActivityPBContact mTExperienceSearchActivityPBContact = MTExperienceSearchActivityPBContact.this;
                if (!Character.isLetter(cCharAt)) {
                    AL02fFI aL02fFI6 = mTExperienceSearchActivityPBContact.binding;
                    if (aL02fFI6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        aL02fFI2 = aL02fFI6;
                    }
                    aL02fFI2.xINpNt2d.osx7Pl0E("#");
                    return;
                }
                AL02fFI aL02fFI7 = mTExperienceSearchActivityPBContact.binding;
                if (aL02fFI7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    aL02fFI2 = aL02fFI7;
                }
                PBFastScrollerLinearLayout pBFastScrollerLinearLayout = aL02fFI2.xINpNt2d;
                String strValueOf = String.valueOf(cCharAt);
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String upperCase = strValueOf.toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                pBFastScrollerLinearLayout.osx7Pl0E(upperCase);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements PBAlphaNumericSearchView.AAnYcst {
        public LNd998w() {
        }

        @Override // com.paytmbank.contactDiscovery.widget.PBAlphaNumericSearchView.AAnYcst
        public void eszJ2B0a(View view, boolean z10) {
            if (z10) {
                MTExperienceSearchActivityPBContact.this.t6vEnjR().hk3cm("keyboard_type_switched", "Numeric_to_Alphabet");
            } else {
                MTExperienceSearchActivityPBContact.this.t6vEnjR().hk3cm("keyboard_type_switched", "Alphabet_to_Numeric");
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public N1vNRFSd(Function1 function) {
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements PBAlphaNumericSearchView.RFQ3AA8 {
        public int eszJ2B0a;

        public RFQ3AA8() {
        }

        @Override // com.paytmbank.contactDiscovery.widget.PBAlphaNumericSearchView.RFQ3AA8
        public void afterTextChanged(Editable editable) {
            String string = StringsKt.trim((CharSequence) String.valueOf(editable)).toString();
            AL02fFI aL02fFI = null;
            if (string.length() != this.eszJ2B0a + 1 && string.length() != this.eszJ2B0a - 1) {
                String strEszJ2B0a = HicDZW.eszJ2B0a.eszJ2B0a(string);
                if (!Intrinsics.areEqual(strEszJ2B0a, string) && KeEzd6Yp.aXYSYCVY(strEszJ2B0a)) {
                    AL02fFI aL02fFI2 = MTExperienceSearchActivityPBContact.this.binding;
                    if (aL02fFI2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        aL02fFI2 = null;
                    }
                    aL02fFI2.zYD7SXW6.gmzPK.getEditText().setText(strEszJ2B0a);
                    AL02fFI aL02fFI3 = MTExperienceSearchActivityPBContact.this.binding;
                    if (aL02fFI3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        aL02fFI3 = null;
                    }
                    aL02fFI3.zYD7SXW6.gmzPK.getEditText().setSelection(strEszJ2B0a.length());
                    string = strEszJ2B0a;
                }
            }
            this.eszJ2B0a = string.length();
            try {
                if (string.length() == 0) {
                    AL02fFI aL02fFI4 = MTExperienceSearchActivityPBContact.this.binding;
                    if (aL02fFI4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        aL02fFI4 = null;
                    }
                    RecyclerView.GU39Hcg adapter = aL02fFI4.ca3iT.getAdapter();
                    if ((adapter != null ? adapter.getItemCount() : 0) > 0) {
                        AL02fFI aL02fFI5 = MTExperienceSearchActivityPBContact.this.binding;
                        if (aL02fFI5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            aL02fFI = aL02fFI5;
                        }
                        aL02fFI.ca3iT.smoothScrollToPosition(0);
                    }
                }
            } catch (Exception e10) {
                if (e10.getMessage() == null) {
                    e10.getLocalizedMessage();
                }
            }
            MTExperienceSearchActivityPBContact.this.d(string);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends BottomSheetBehavior.W7Cnq5 {
        public XbU7b() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onSlide(View bottomSheet, float f10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onStateChanged(View bottomSheet, int i10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            if (i10 == 3) {
                MTExperienceSearchActivityPBContact.this.a(true);
            }
            if (i10 == 4) {
                MTExperienceSearchActivityPBContact.this.a(false);
            }
            if (i10 == 4 || i10 == 5) {
                MTExperienceSearchActivityPBContact.this.finish();
            }
        }
    }

    public static final Unit c7YX1WU9(MTExperienceSearchActivityPBContact mTExperienceSearchActivityPBContact, boolean z10) {
        AL02fFI aL02fFI = mTExperienceSearchActivityPBContact.binding;
        if (aL02fFI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI = null;
        }
        LinearLayout proceedBtn = aL02fFI.dNE3s;
        Intrinsics.checkNotNullExpressionValue(proceedBtn, "proceedBtn");
        PxxW8Q1.q1ORKN(proceedBtn, z10);
        return Unit.INSTANCE;
    }

    public static final void dUMDR3(MTExperienceSearchActivityPBContact mTExperienceSearchActivityPBContact, View view) {
        mTExperienceSearchActivityPBContact.h();
    }

    public static final Boolean fUgw8K() {
        ContactInterface contactInterfaceAXYSYCVY = PxxW8Q1.aXYSYCVY();
        if (contactInterfaceAXYSYCVY != null) {
            return Boolean.valueOf(contactInterfaceAXYSYCVY.getBooleanFromGTM("pbIsMtContactPermissionPrivacyTextVisible", true));
        }
        return null;
    }

    public static final void iKLSkMU1(MTExperienceSearchActivityPBContact mTExperienceSearchActivityPBContact) {
        BottomSheetBehavior bottomSheetBehavior = mTExperienceSearchActivityPBContact.bottomSheetBehavior;
        if (bottomSheetBehavior == null || bottomSheetBehavior.getState() != 3) {
            return;
        }
        mTExperienceSearchActivityPBContact.a(true);
    }

    public static final boolean jjhZYMmG(MTExperienceSearchActivityPBContact mTExperienceSearchActivityPBContact, View view, MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() != 4) {
            return false;
        }
        mTExperienceSearchActivityPBContact.finish();
        return true;
    }

    public static final Unit nhkrxQ(MTExperienceSearchActivityPBContact mTExperienceSearchActivityPBContact, Triple it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        mTExperienceSearchActivityPBContact.gWHlGdCk((ContactDetail) it2.getThird());
        return Unit.INSTANCE;
    }

    public static final void pLwVUFgf(MTExperienceSearchActivityPBContact mTExperienceSearchActivityPBContact, View view) {
        mTExperienceSearchActivityPBContact.f();
    }

    public static final Unit qLTwSRg(MTExperienceSearchActivityPBContact mTExperienceSearchActivityPBContact, Pair it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        String str = (String) it2.getFirst();
        AL02fFI aL02fFI = mTExperienceSearchActivityPBContact.binding;
        AL02fFI aL02fFI2 = null;
        if (aL02fFI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI = null;
        }
        PxxW8Q1.rjljd6i(aL02fFI.zYD7SXW6.vo5p9AUA, str);
        AL02fFI aL02fFI3 = mTExperienceSearchActivityPBContact.binding;
        if (aL02fFI3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aL02fFI2 = aL02fFI3;
        }
        aL02fFI2.zYD7SXW6.vo5p9AUA.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(mTExperienceSearchActivityPBContact, ((Number) it2.getSecond()).intValue()));
        return Unit.INSTANCE;
    }

    public static final Unit qfNLGfG(MTExperienceSearchActivityPBContact mTExperienceSearchActivityPBContact, Void r10) {
        mTExperienceSearchActivityPBContact.k();
        return Unit.INSTANCE;
    }

    public static final void rIHX3(MTExperienceSearchActivityPBContact mTExperienceSearchActivityPBContact, View view) {
        mTExperienceSearchActivityPBContact.wF4dOnYr();
    }

    public static final Unit sRtu3PUY(MTExperienceSearchActivityPBContact mTExperienceSearchActivityPBContact, Void r10) {
        Intent intentELbhX59K = O5Z56VT6.eLbhX59K(O5Z56VT6.eszJ2B0a, mTExperienceSearchActivityPBContact, O5Z56VT6.RFQ3AA8.SEND_MONEY_TO_MOBILE.b(), false, 4, null);
        intentELbhX59K.putExtra("flowType", U080F.SEARCH_CONTACT.b());
        mTExperienceSearchActivityPBContact.startActivity(intentELbhX59K);
        return Unit.INSTANCE;
    }

    public static final void tsE7SX(MTExperienceSearchActivityPBContact mTExperienceSearchActivityPBContact, AppCompatTextView appCompatTextView, View view) {
        Context context = appCompatTextView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        mTExperienceSearchActivityPBContact.unpHX(context);
    }

    public static final Unit utI2b6(MTExperienceSearchActivityPBContact mTExperienceSearchActivityPBContact, Void r10) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts(SFMiYa.KEY_PACKAGE, mTExperienceSearchActivityPBContact.getPackageName(), null));
        mTExperienceSearchActivityPBContact.startActivityForResult(intent, 101);
        return Unit.INSTANCE;
    }

    public static final void vzUOf(MTExperienceSearchActivityPBContact mTExperienceSearchActivityPBContact, View view) {
        mTExperienceSearchActivityPBContact.g();
    }

    public static final Unit ytgMq(MTExperienceSearchActivityPBContact mTExperienceSearchActivityPBContact, ArrayList arrayList) {
        mTExperienceSearchActivityPBContact.rVVCuD(false);
        mTExperienceSearchActivityPBContact.b(!(arrayList == null || arrayList.isEmpty()));
        GU39Hcg gU39HcgLMYBjm1Z = mTExperienceSearchActivityPBContact.lMYBjm1Z();
        Intrinsics.checkNotNull(arrayList);
        gU39HcgLMYBjm1Z.q1ORKN(arrayList);
        return Unit.INSTANCE;
    }

    public final void b(boolean show) {
        AL02fFI aL02fFI = this.binding;
        if (aL02fFI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI = null;
        }
        PBFastScrollerLinearLayout indexBar = aL02fFI.xINpNt2d;
        Intrinsics.checkNotNullExpressionValue(indexBar, "indexBar");
        PxxW8Q1.dUI84(indexBar, show);
    }

    @Override // com.paytmbank.contactDiscovery.common.PBFastScrollerLinearLayout.MY3jR
    public void c(String data) {
        String contactName;
        Intrinsics.checkNotNullParameter(data, "data");
        AL02fFI aL02fFI = null;
        a0.vY04b(t6vEnjR(), "fast_scroll_used", null, 2, null);
        ArrayList arrayListRjljd6i = lMYBjm1Z().rjljd6i();
        if (Intrinsics.areEqual(data, getString(CWlPQz9u.bank_contact_star_index))) {
            AL02fFI aL02fFI2 = this.binding;
            if (aL02fFI2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aL02fFI = aL02fFI2;
            }
            RecyclerView.VI3TfJlk layoutManager = aL02fFI.ca3iT.getLayoutManager();
            if (layoutManager != null) {
                layoutManager.scrollToPosition(0);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(data, "#")) {
            ListIterator listIterator = arrayListRjljd6i.listIterator(arrayListRjljd6i.size());
            Intrinsics.checkNotNullExpressionValue(listIterator, "listIterator(...)");
            while (listIterator.hasPrevious()) {
                Object objPrevious = listIterator.previous();
                Intrinsics.checkNotNullExpressionValue(objPrevious, "previous(...)");
                IJRDataModel iJRDataModel = (IJRDataModel) objPrevious;
                if ((iJRDataModel instanceof ContactDetail) && (contactName = ((ContactDetail) iJRDataModel).getContactName()) != null && Character.isLetter(contactName.charAt(0))) {
                    AL02fFI aL02fFI3 = this.binding;
                    if (aL02fFI3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        aL02fFI = aL02fFI3;
                    }
                    RecyclerView.VI3TfJlk layoutManager2 = aL02fFI.ca3iT.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    ((LinearLayoutManager) layoutManager2).scrollToPositionWithOffset(listIterator.nextIndex(), 0);
                    return;
                }
            }
            return;
        }
        int size = arrayListRjljd6i.size();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            Object obj = arrayListRjljd6i.get(i10);
            i10++;
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (xDFeab8G(data, (IJRDataModel) obj)) {
                AL02fFI aL02fFI4 = this.binding;
                if (aL02fFI4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    aL02fFI = aL02fFI4;
                }
                RecyclerView.VI3TfJlk layoutManager3 = aL02fFI.ca3iT.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager3, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                ((LinearLayoutManager) layoutManager3).scrollToPositionWithOffset(i11, 0);
                return;
            }
            i11 = i12;
        }
    }

    public final void d(String text) {
        try {
            if (this.mAdapter != null) {
                AL02fFI aL02fFI = this.binding;
                if (aL02fFI == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aL02fFI = null;
                }
                aL02fFI.dNE3s.setClickable(true);
                lMYBjm1Z().mTWLV(text);
            }
        } catch (Exception unused) {
        }
        if (text.length() == 0) {
            getWindow().setSoftInputMode(37);
        } else {
            getWindow().setSoftInputMode(16);
        }
        b(text.length() == 0);
    }

    public final Boolean e6J7pX() {
        return (Boolean) this.isPrivacyTextVisible.getValue();
    }

    public final void egsKh() {
        AL02fFI aL02fFI = this.binding;
        AL02fFI aL02fFI2 = null;
        if (aL02fFI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI = null;
        }
        aL02fFI.zYD7SXW6.fdmP9GD.setOnClickListener(new View.OnClickListener() { // from class: f8.HicDZW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MTExperienceSearchActivityPBContact.pLwVUFgf(this.njNibPNp, view);
            }
        });
        AL02fFI aL02fFI3 = this.binding;
        if (aL02fFI3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI3 = null;
        }
        aL02fFI3.zYD7SXW6.i2VlO.setOnClickListener(new View.OnClickListener() { // from class: f8.JQAVH
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MTExperienceSearchActivityPBContact.vzUOf(this.njNibPNp, view);
            }
        });
        AL02fFI aL02fFI4 = this.binding;
        if (aL02fFI4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI4 = null;
        }
        aL02fFI4.zYD7SXW6.zigsCJW.setOnClickListener(new View.OnClickListener() { // from class: f8.Lx1jI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MTExperienceSearchActivityPBContact.dUMDR3(this.njNibPNp, view);
            }
        });
        AL02fFI aL02fFI5 = this.binding;
        if (aL02fFI5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aL02fFI2 = aL02fFI5;
        }
        aL02fFI2.dNE3s.setOnClickListener(new View.OnClickListener() { // from class: f8.Bv3FS
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MTExperienceSearchActivityPBContact.rIHX3(this.njNibPNp, view);
            }
        });
    }

    public final void f4bPf() {
        BottomSheetBehavior bottomSheetBehavior = this.bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setBottomSheetCallback(new XbU7b());
        }
    }

    @Override // com.paytmbank.contactDiscovery.h
    public Gyx10a fdmP9GD() {
        return Gyx10a.CONTACT;
    }

    @Override // com.paytmbank.contactDiscovery.common.PBFastScrollerLinearLayout.MY3jR
    public void fk0tr(boolean show, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        AL02fFI aL02fFI = null;
        if (!show) {
            AL02fFI aL02fFI2 = this.binding;
            if (aL02fFI2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aL02fFI = aL02fFI2;
            }
            AppCompatTextView indexPreview = aL02fFI.fdmP9GD;
            Intrinsics.checkNotNullExpressionValue(indexPreview, "indexPreview");
            PxxW8Q1.osx7Pl0E(indexPreview);
            return;
        }
        AL02fFI aL02fFI3 = this.binding;
        if (aL02fFI3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI3 = null;
        }
        aL02fFI3.fdmP9GD.setText(text);
        AL02fFI aL02fFI4 = this.binding;
        if (aL02fFI4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI4 = null;
        }
        AppCompatTextView indexPreview2 = aL02fFI4.fdmP9GD;
        Intrinsics.checkNotNullExpressionValue(indexPreview2, "indexPreview");
        PxxW8Q1.oZ7qYn(indexPreview2, false, 1, null);
    }

    public final void fuOP47Cb() {
        if (VX4rr.eLbhX59K(this)) {
            vuQglJb();
            t6vEnjR().t6NhO2(getIntent().getBooleanExtra("syncData", false));
            return;
        }
        AL02fFI aL02fFI = this.binding;
        AL02fFI aL02fFI2 = null;
        if (aL02fFI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI = null;
        }
        PBAlphaNumericSearchView pBAlphaNumericSearchView = aL02fFI.zYD7SXW6.gmzPK;
        AL02fFI aL02fFI3 = this.binding;
        if (aL02fFI3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI3 = null;
        }
        TextView textView = aL02fFI3.zYD7SXW6.vo5p9AUA;
        AL02fFI aL02fFI4 = this.binding;
        if (aL02fFI4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI4 = null;
        }
        PxxW8Q1.zPJpxWz(pBAlphaNumericSearchView, textView, aL02fFI4.gmzPK);
        AL02fFI aL02fFI5 = this.binding;
        if (aL02fFI5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI5 = null;
        }
        ConstraintLayout root = aL02fFI5.vskcqLTQ.getRoot();
        AL02fFI aL02fFI6 = this.binding;
        if (aL02fFI6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI6 = null;
        }
        AppCompatTextView appCompatTextView = aL02fFI6.vo5p9AUA;
        AL02fFI aL02fFI7 = this.binding;
        if (aL02fFI7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI7 = null;
        }
        PxxW8Q1.uTIfLNK0(root, appCompatTextView, aL02fFI7.vskcqLTQ.pz7TsV);
        AL02fFI aL02fFI8 = this.binding;
        if (aL02fFI8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI8 = null;
        }
        aL02fFI8.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: f8.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MTExperienceSearchActivityPBContact.a(view);
            }
        });
        if (Intrinsics.areEqual(e6J7pX(), Boolean.TRUE)) {
            AL02fFI aL02fFI9 = this.binding;
            if (aL02fFI9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aL02fFI9 = null;
            }
            AppCompatTextView appCompatTextView2 = aL02fFI9.vskcqLTQ.fdmP9GD;
            AL02fFI aL02fFI10 = this.binding;
            if (aL02fFI10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aL02fFI10 = null;
            }
            PxxW8Q1.uTIfLNK0(appCompatTextView2, aL02fFI10.vskcqLTQ.dNE3s);
            AL02fFI aL02fFI11 = this.binding;
            if (aL02fFI11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aL02fFI2 = aL02fFI11;
            }
            final AppCompatTextView appCompatTextView3 = aL02fFI2.vskcqLTQ.fdmP9GD;
            appCompatTextView3.setOnClickListener(new View.OnClickListener() { // from class: f8.W7Cnq5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MTExperienceSearchActivityPBContact.tsE7SX(this.njNibPNp, appCompatTextView3, view);
                }
            });
        }
    }

    public final void gWHlGdCk(ContactDetail contactDetail) {
        lMYBjm1Z().qLLw0g(null);
        Intent intent = new Intent();
        intent.putExtra(SFMiYa.CONTACT_MSG, contactDetail);
        setResult(-1, intent);
        finish();
    }

    public final void j() {
        pJRO5();
        AL02fFI aL02fFI = this.binding;
        if (aL02fFI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI = null;
        }
        ConstraintLayout constraintLayout = aL02fFI.zigsCJW;
        if (constraintLayout != null) {
            constraintLayout.setPadding(0, KeEzd6Yp.eszJ2B0a(16), 0, 0);
        }
    }

    public final void j22Ow9vN() {
        jac3rpKK(new GU39Hcg(this, t6vEnjR()));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        AL02fFI aL02fFI = this.binding;
        AL02fFI aL02fFI2 = null;
        if (aL02fFI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI = null;
        }
        aL02fFI.ca3iT.setLayoutManager(linearLayoutManager);
        AL02fFI aL02fFI3 = this.binding;
        if (aL02fFI3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI3 = null;
        }
        aL02fFI3.ca3iT.setAdapter(lMYBjm1Z());
        AL02fFI aL02fFI4 = this.binding;
        if (aL02fFI4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI4 = null;
        }
        aL02fFI4.zYD7SXW6.gmzPK.setHint(getString(CWlPQz9u.bank_contact_search_contacts_hint));
        AL02fFI aL02fFI5 = this.binding;
        if (aL02fFI5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI5 = null;
        }
        aL02fFI5.zYD7SXW6.gmzPK.setInputTypeAlpha(8192);
        AL02fFI aL02fFI6 = this.binding;
        if (aL02fFI6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI6 = null;
        }
        aL02fFI6.zYD7SXW6.gmzPK.zDWsfFRp(new RFQ3AA8());
        AL02fFI aL02fFI7 = this.binding;
        if (aL02fFI7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aL02fFI2 = aL02fFI7;
        }
        aL02fFI2.zYD7SXW6.gmzPK.eLbhX59K(new LNd998w());
    }

    public final void k() {
        if (fc6oya3h.RFQ3AA8.eszJ2B0a(this, "android.permission.READ_CONTACTS") != 0) {
            requestPermissions(new String[]{"android.permission.READ_CONTACTS"}, 1);
            return;
        }
        rVVCuD(true);
        vuQglJb();
        AL02fFI aL02fFI = this.binding;
        AL02fFI aL02fFI2 = null;
        if (aL02fFI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI = null;
        }
        ConstraintLayout root = aL02fFI.vskcqLTQ.getRoot();
        AL02fFI aL02fFI3 = this.binding;
        if (aL02fFI3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI3 = null;
        }
        PxxW8Q1.zPJpxWz(root, aL02fFI3.vo5p9AUA);
        AL02fFI aL02fFI4 = this.binding;
        if (aL02fFI4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI4 = null;
        }
        PBAlphaNumericSearchView pBAlphaNumericSearchView = aL02fFI4.zYD7SXW6.gmzPK;
        AL02fFI aL02fFI5 = this.binding;
        if (aL02fFI5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aL02fFI2 = aL02fFI5;
        }
        PxxW8Q1.uTIfLNK0(pBAlphaNumericSearchView, aL02fFI2.gmzPK);
        t6vEnjR().t6NhO2(false);
    }

    public final GU39Hcg lMYBjm1Z() {
        GU39Hcg gU39Hcg = this.mAdapter;
        if (gU39Hcg != null) {
            return gU39Hcg;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        return null;
    }

    public final void o() {
        t6vEnjR().fxjjp3L().observe(this, new N1vNRFSd(new Function1() { // from class: f8.SFMiYa
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MTExperienceSearchActivityPBContact.ytgMq(this.njNibPNp, (ArrayList) obj);
            }
        }));
        t6vEnjR().lAA5v0F().observe(this, new N1vNRFSd(new Function1() { // from class: f8.U080F
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MTExperienceSearchActivityPBContact.sRtu3PUY(this.njNibPNp, (Void) obj);
            }
        }));
        t6vEnjR().bbHLTg0().observe(this, new N1vNRFSd(new Function1() { // from class: f8.VI3TfJlk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MTExperienceSearchActivityPBContact.qfNLGfG(this.njNibPNp, (Void) obj);
            }
        }));
        t6vEnjR().lLajV96G().observe(this, new N1vNRFSd(new Function1() { // from class: f8.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MTExperienceSearchActivityPBContact.utI2b6(this.njNibPNp, (Void) obj);
            }
        }));
        t6vEnjR().rOicYIrx().observe(this, new N1vNRFSd(new Function1() { // from class: f8.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MTExperienceSearchActivityPBContact.c7YX1WU9(this.njNibPNp, ((Boolean) obj).booleanValue());
            }
        }));
        t6vEnjR().dQccS3().observe(this, new N1vNRFSd(new Function1() { // from class: f8.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MTExperienceSearchActivityPBContact.qLTwSRg(this.njNibPNp, (Pair) obj);
            }
        }));
        t6vEnjR().xaBTL6e().observe(this, new N1vNRFSd(new Function1() { // from class: f8.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MTExperienceSearchActivityPBContact.nhkrxQ(this.njNibPNp, (Triple) obj);
            }
        }));
    }

    @Override // com.paytmbank.contactDiscovery.S, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 101) {
            if (fc6oya3h.RFQ3AA8.eszJ2B0a(this, "android.permission.READ_CONTACTS") != 0) {
                return;
            }
            rVVCuD(true);
            k();
            return;
        }
        if (requestCode == 3118 && resultCode == -1) {
            h();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AL02fFI aL02fFIAXYSYCVY = AL02fFI.aXYSYCVY(getLayoutInflater());
        this.binding = aL02fFIAXYSYCVY;
        AL02fFI aL02fFI = null;
        if (aL02fFIAXYSYCVY == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFIAXYSYCVY = null;
        }
        setContentView(aL02fFIAXYSYCVY.getRoot());
        AL02fFI aL02fFI2 = this.binding;
        if (aL02fFI2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI2 = null;
        }
        this.bottomSheetBehavior = BottomSheetBehavior.from(aL02fFI2.zigsCJW);
        AL02fFI aL02fFI3 = this.binding;
        if (aL02fFI3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aL02fFI = aL02fFI3;
        }
        aL02fFI.zigsCJW.postDelayed(new Runnable() { // from class: f8.GU39Hcg
            @Override // java.lang.Runnable
            public final void run() {
                MTExperienceSearchActivityPBContact.iKLSkMU1(this.njNibPNp);
            }
        }, 1000L);
        j();
        BottomSheetBehavior bottomSheetBehavior = this.bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(3);
        }
        BottomSheetBehavior bottomSheetBehavior2 = this.bottomSheetBehavior;
        if (bottomSheetBehavior2 != null) {
            bottomSheetBehavior2.setDraggable(true);
        }
        BottomSheetBehavior bottomSheetBehavior3 = this.bottomSheetBehavior;
        if (bottomSheetBehavior3 != null) {
            bottomSheetBehavior3.setHideable(true);
        }
        BottomSheetBehavior bottomSheetBehavior4 = this.bottomSheetBehavior;
        if (bottomSheetBehavior4 != null) {
            bottomSheetBehavior4.setPeekHeight(300);
        }
        v5dmPkk();
        f4bPf();
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        tEbMphw((a0) new KpPYc30(this, new JQAVH(application)).eszJ2B0a(a0.class));
        t6vEnjR().mO2eijT(getIntent().getBooleanExtra("isV4Revamp", false));
        s();
        egsKh();
        j22Ow9vN();
        o();
        rpQQ1bZ();
        fuOP47Cb();
        rVVCuD(true);
        t6vEnjR().hk3cm("mt_p2p_send_money_contact_loaded", t6vEnjR().vtWRdB6());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (requestCode == 1) {
            if (VX4rr.q1ORKN(grantResults)) {
                t6vEnjR().hk3cm("allow_contact_access_clicked", "permission_granted");
                k();
            } else {
                t6vEnjR().hk3cm("allow_contact_access_clicked", SFMiYa.WEEX_GPS_STATUS_CODE_PERMISSION_DENIED);
                if (!ypmo8tp.AAnYcst.eTQUrp(this, "android.permission.READ_CONTACTS") && Intrinsics.areEqual(kbvYIwF(), Boolean.TRUE)) {
                    t6vEnjR().rGuJugJ();
                }
                AL02fFI aL02fFI = this.binding;
                if (aL02fFI == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aL02fFI = null;
                }
                LinearLayout proceedBtn = aL02fFI.dNE3s;
                Intrinsics.checkNotNullExpressionValue(proceedBtn, "proceedBtn");
                PxxW8Q1.dUI84(proceedBtn, true);
            }
        }
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        BottomSheetBehavior bottomSheetBehavior = this.bottomSheetBehavior;
        if (bottomSheetBehavior == null || bottomSheetBehavior.getState() != 3) {
            return;
        }
        a(true);
    }

    public final int pJRO5() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public final void rVVCuD(boolean visibility) {
        AL02fFI aL02fFI = null;
        if (visibility) {
            AL02fFI aL02fFI2 = this.binding;
            if (aL02fFI2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aL02fFI = aL02fFI2;
            }
            aL02fFI.ca3iT.setPadding(0, PxxW8Q1.eszJ2B0a(12), 0, 0);
            return;
        }
        AL02fFI aL02fFI3 = this.binding;
        if (aL02fFI3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI3 = null;
        }
        aL02fFI3.ca3iT.setPadding(0, PxxW8Q1.eszJ2B0a(12), 0, PxxW8Q1.eszJ2B0a(100));
        AL02fFI aL02fFI4 = this.binding;
        if (aL02fFI4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI4 = null;
        }
        RecyclerView rvSearchList = aL02fFI4.ca3iT;
        Intrinsics.checkNotNullExpressionValue(rvSearchList, "rvSearchList");
        PxxW8Q1.oZ7qYn(rvSearchList, false, 1, null);
    }

    public final void rpQQ1bZ() {
        AL02fFI aL02fFI = this.binding;
        AL02fFI aL02fFI2 = null;
        if (aL02fFI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI = null;
        }
        aL02fFI.xINpNt2d.setVerticalIndexMargin(3.2f);
        AL02fFI aL02fFI3 = this.binding;
        if (aL02fFI3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI3 = null;
        }
        PBFastScrollerLinearLayout pBFastScrollerLinearLayout = aL02fFI3.xINpNt2d;
        AL02fFI aL02fFI4 = this.binding;
        if (aL02fFI4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI4 = null;
        }
        RecyclerView rvSearchList = aL02fFI4.ca3iT;
        Intrinsics.checkNotNullExpressionValue(rvSearchList, "rvSearchList");
        pBFastScrollerLinearLayout.zDWsfFRp(rvSearchList, HicDZW.eszJ2B0a.zDWsfFRp(), this);
        AL02fFI aL02fFI5 = this.binding;
        if (aL02fFI5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aL02fFI2 = aL02fFI5;
        }
        aL02fFI2.ca3iT.addOnScrollListener(new AAnYcst());
    }

    public final void s() {
        t6vEnjR().pRC4y(getIntent());
        b(false);
        AL02fFI aL02fFI = this.binding;
        AL02fFI aL02fFI2 = null;
        if (aL02fFI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI = null;
        }
        aL02fFI.zYD7SXW6.dNE3s.setText(getString(CWlPQz9u.bank_contact_search_contacts_header));
        AL02fFI aL02fFI3 = this.binding;
        if (aL02fFI3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI3 = null;
        }
        aL02fFI3.zYD7SXW6.ca3iT.setVisibility(8);
        AL02fFI aL02fFI4 = this.binding;
        if (aL02fFI4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI4 = null;
        }
        ConstraintLayout constraintLayout = aL02fFI4.zigsCJW;
        AL02fFI aL02fFI5 = this.binding;
        if (aL02fFI5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI5 = null;
        }
        ConstraintLayout root = aL02fFI5.zYD7SXW6.getRoot();
        AL02fFI aL02fFI6 = this.binding;
        if (aL02fFI6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aL02fFI2 = aL02fFI6;
        }
        vo5p9AUA(constraintLayout, root, aL02fFI2.ca3iT);
    }

    public final a0 t6vEnjR() {
        a0 a0Var = this.viewModel;
        if (a0Var != null) {
            return a0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void tEbMphw(a0 a0Var) {
        Intrinsics.checkNotNullParameter(a0Var, "<set-?>");
        this.viewModel = a0Var;
    }

    public final void unpHX(Context context) {
        AjKBk.eszJ2B0a.eLbhX59K(context, true);
    }

    public final void v5dmPkk() {
        AL02fFI aL02fFI = this.binding;
        if (aL02fFI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI = null;
        }
        aL02fFI.zigsCJW.setOnTouchListener(new View.OnTouchListener() { // from class: f8.VVpVRy
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return MTExperienceSearchActivityPBContact.jjhZYMmG(this.njNibPNp, view, motionEvent);
            }
        });
    }

    public final void vuQglJb() {
        getWindow().setSoftInputMode(4);
        Boolean boolKHUok5hr = t6vEnjR().kHUok5hr();
        AL02fFI aL02fFI = this.binding;
        if (aL02fFI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI = null;
        }
        PBAlphaNumericSearchView etSearch = aL02fFI.zYD7SXW6.gmzPK;
        Intrinsics.checkNotNullExpressionValue(etSearch, "etSearch");
        njNibPNp(boolKHUok5hr, etSearch);
    }

    public final void wF4dOnYr() {
        AL02fFI aL02fFI = this.binding;
        if (aL02fFI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI = null;
        }
        aL02fFI.dNE3s.setClickable(false);
        if (!TextUtils.isEmpty("filterNumber") && HicDZW.eszJ2B0a.ivfTYNl("filterNumber")) {
            gWHlGdCk(new ContactDetail(null, null, null, null, null, null, "filterNumber", 0, null, null, null, 1983, null));
            return;
        }
        AL02fFI aL02fFI2 = this.binding;
        if (aL02fFI2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aL02fFI2 = null;
        }
        aL02fFI2.dNE3s.setClickable(false);
        a0 a0VarT6vEnjR = t6vEnjR();
        String string = getString(CWlPQz9u.bank_contact_enter_valid_mobile);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        a0.ueK9oLv(a0VarT6vEnjR, string, 0, 2, null);
    }

    public final boolean xDFeab8G(String query, IJRDataModel item) {
        String contactName;
        return (item instanceof ContactDetail) && (contactName = ((ContactDetail) item).getContactName()) != null && contactName.length() > 0 && Intrinsics.areEqual(String.valueOf(contactName.charAt(0)), query);
    }

    @Override // com.paytmbank.contactDiscovery.h
    public String xINpNt2d() {
        return t6vEnjR().lRish();
    }

    public final void jac3rpKK(GU39Hcg gU39Hcg) {
        Intrinsics.checkNotNullParameter(gU39Hcg, lLImZ.UxHbVWSmKtpR);
        this.mAdapter = gU39Hcg;
    }

    public static final void a(View view) {
    }
}
