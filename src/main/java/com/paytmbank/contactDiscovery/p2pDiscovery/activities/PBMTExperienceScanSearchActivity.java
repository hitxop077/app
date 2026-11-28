package com.paytmbank.contactDiscovery.p2pDiscovery.activities;

import android.app.Activity;
import android.app.Application;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.W7Cnq5;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.paytm.network.utils.RedirectTrail;
import com.paytmbank.contactDiscovery.AXWzg4r;
import com.paytmbank.contactDiscovery.CTABean;
import com.paytmbank.contactDiscovery.HicDZW;
import com.paytmbank.contactDiscovery.JQAVH;
import com.paytmbank.contactDiscovery.Jg4Z0Io9;
import com.paytmbank.contactDiscovery.MY3jR;
import com.paytmbank.contactDiscovery.O5Z56VT6;
import com.paytmbank.contactDiscovery.b0;
import com.paytmbank.contactDiscovery.contact.communicator.ContactInterface;
import com.paytmbank.contactDiscovery.h;
import com.paytmbank.contactDiscovery.p2pDiscovery.activities.PBMTExperienceScanSearchActivity;
import com.paytmbank.contactDiscovery.utils.PBShimmerFrameLayout;
import com.paytmbank.contactDiscovery.widget.PBAlphaNumericSearchView;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.walletnew.utilitycommon.common.model.ContactDetail;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import com.paytmbank.walletnew.walletforMT.WalletAPIManager;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p072c8.Bv3FS;
import p072c8.CWlPQz9u;
import p072c8.DrXCNOo9;
import p072c8.EzDLb;
import p072c8.Gyx10a;
import p072c8.KeEzd6Yp;
import p072c8.Lx1jI;
import p072c8.MTTopViewBean;
import p072c8.PNhZ1c;
import p072c8.PxxW8Q1;
import p072c8.QChIE25g;
import p072c8.U080F;
import p072c8.XbU7b;
import p497q7.SFMiYa;
import p497q7.VX4rr;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \u0097\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0098\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\bH\u0003¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010#\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u00102\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00170\u001f2\u0006\u0010\"\u001a\u00020!H\u0017¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010\u0005J)\u0010)\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u00102\b\u0010(\u001a\u0004\u0018\u00010'H\u0014¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\bH\u0014¢\u0006\u0004\b+\u0010\u0005J\u000f\u0010,\u001a\u00020\bH\u0007¢\u0006\u0004\b,\u0010\u0005J\u001f\u0010/\u001a\u00020\b2\u0006\u0010-\u001a\u00020\u00102\u0006\u0010(\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\bH\u0017¢\u0006\u0004\b1\u0010\u0005J\u0017\u00101\u001a\u00020\b2\u0006\u00102\u001a\u00020\u0017H\u0016¢\u0006\u0004\b1\u00103J\u0017\u00104\u001a\u00020\b2\u0006\u00102\u001a\u00020\u0017H\u0017¢\u0006\u0004\b4\u00103J/\u0010:\u001a\u00020\b2\u0006\u00105\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u00062\b\u00107\u001a\u0004\u0018\u00010\u00172\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J\u0015\u0010=\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u0017¢\u0006\u0004\b=\u0010>J\u0015\u0010@\u001a\u00020\u00172\u0006\u0010?\u001a\u00020\u0017¢\u0006\u0004\b@\u0010AJ\u0017\u00104\u001a\u00020\b2\u0006\u0010B\u001a\u00020\u0006H\u0002¢\u0006\u0004\b4\u0010\nJ\u001d\u0010E\u001a\u00020\b2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020.0CH\u0002¢\u0006\u0004\bE\u0010FJ%\u0010J\u001a\u00020\b2\b\u0010H\u001a\u0004\u0018\u00010G2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\bJ\u0010KJ!\u0010N\u001a\u00020\b2\u0006\u0010L\u001a\u00020\u00062\b\b\u0002\u0010M\u001a\u00020\u0006H\u0002¢\u0006\u0004\bN\u0010OJ\u001f\u00101\u001a\u00020\b2\u0006\u0010P\u001a\u00020\u00172\u0006\u0010Q\u001a\u00020\u0006H\u0002¢\u0006\u0004\b1\u0010RJ\u000f\u0010S\u001a\u00020\u0017H\u0002¢\u0006\u0004\bS\u0010\u0019J£\u0001\u0010g\u001a\u00020\b2\u0006\u0010U\u001a\u00020T2\n\b\u0002\u0010V\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010W\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010X\u001a\u00020\u00062\b\b\u0002\u0010Y\u001a\u00020\u00062\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010[\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010^\u001a\u0004\u0018\u00010]2\n\b\u0002\u0010`\u001a\u0004\u0018\u00010_2\n\b\u0002\u0010b\u001a\u0004\u0018\u00010a2\n\b\u0002\u0010d\u001a\u0004\u0018\u00010c2\n\b\u0002\u0010f\u001a\u0004\u0018\u00010eH\u0002¢\u0006\u0004\bg\u0010hR\u001b\u0010n\u001a\u00020i8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR\u001b\u0010s\u001a\u00020o8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bp\u0010k\u001a\u0004\bq\u0010rR\u001b\u0010x\u001a\u00020t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bu\u0010k\u001a\u0004\bv\u0010wR\u001e\u0010}\u001a\n\u0012\u0004\u0012\u00020z\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0016\u0010\u007f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010~R\u0016\u0010Q\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010~R\u001f\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020.0C8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R&\u00107\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0005\b\u0085\u0001\u0010\u0019\"\u0005\b\u0086\u0001\u00103R\u001a\u0010\u008a\u0001\u001a\u00030\u0087\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R*\u0010\u0092\u0001\u001a\u00030\u008b\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0018\u00109\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0018\u0010\u0096\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0095\u0001\u0010~¨\u0006\u0099\u0001"}, d2 = {"Lcom/paytmbank/contactDiscovery/p2pDiscovery/activities/PBMTExperienceScanSearchActivity;", "Lcom/paytmbank/contactDiscovery/h;", "Lcom/paytmbank/contactDiscovery/JQAVH$MY3jR;", "Lcom/paytmbank/contactDiscovery/Jg4Z0Io9$RFQ3AA8;", "<init>", "()V", "", "visibility", "", "pJRO5", "(Z)V", "s", "v8p4FNN", "j", "dJso1", "u", "", "jMJwZ", "()I", "onResume", "Lc8/Gyx10a;", "fdmP9GD", "()Lc8/Gyx10a;", "", "xINpNt2d", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", CJRWalletConstants.REQUEST_CODE, "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "onBackPressed", SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroy", "xcLzV", "position", "Lc8/XbU7b;", "gGesuy64", "(ILc8/XbU7b;)V", SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "adapterType", "(Ljava/lang/String;)V", "b", "noMatchesAdapterRecent", "noMatchesAdapterContact", "newPhoneNumber", "Lc8/DrXCNOo9;", "binding", "xDFeab8G", "(ZZLjava/lang/String;Lc8/DrXCNOo9;)V", "number", "e", "(Ljava/lang/String;)Z", "input", "t6vEnjR", "(Ljava/lang/String;)Ljava/lang/String;", "hasPermission", "", "gridItemsList", "aXYSYCVY", "(Ljava/util/List;)V", "Lcom/paytmbank/walletnew/utilitycommon/common/model/ContactDetail;", "contactDetail", "methodCalledFrom", "jjhZYMmG", "(Lcom/paytmbank/walletnew/utilitycommon/common/model/ContactDetail;Ljava/lang/String;)V", "fetchContacts", "isAfterGrantPermission", "ivfTYNl", "(ZZ)V", "text", "isContact", "(Ljava/lang/String;Z)V", "p", "Landroid/app/Activity;", "context", "title", "message", "isCancelable", "isTomatoMode", "positiveButtonText", "neutralButtonText", "negativeButtonText", "Lc8/PNhZ1c$RFQ3AA8;", "onDialogPositiveClickListener", "Lc8/PNhZ1c$MY3jR;", "onDialogNegativeClickListener", "Lc8/PNhZ1c$AAnYcst;", "onDialogNeutralClickListener", "Landroid/content/DialogInterface$OnCancelListener;", "onDialogCancelListener", "Landroid/content/DialogInterface$OnDismissListener;", "onDialogDismissListener", "unpHX", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc8/PNhZ1c$RFQ3AA8;Lc8/PNhZ1c$MY3jR;Lc8/PNhZ1c$AAnYcst;Landroid/content/DialogInterface$OnCancelListener;Landroid/content/DialogInterface$OnDismissListener;)V", "Lcom/paytmbank/contactDiscovery/MY3jR;", "njNibPNp", "Lkotlin/Lazy;", "kZTVc", "()Lcom/paytmbank/contactDiscovery/MY3jR;", "payAgainHeaderAdapter", "Lcom/paytmbank/contactDiscovery/AXWzg4r;", "vo5p9AUA", "x1WJE9FH", "()Lcom/paytmbank/contactDiscovery/AXWzg4r;", "PBPermissionAdapter", "Lcom/paytmbank/contactDiscovery/Jg4Z0Io9;", "gmzPK", "d2pAT", "()Lcom/paytmbank/contactDiscovery/Jg4Z0Io9;", "PBScanSearchAdapter", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroid/widget/RelativeLayout;", "zYD7SXW6", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "bottomSheetBehavior", "Z", "showAllItems", "vskcqLTQ", "Ljava/util/List;", "gridItems", "pz7TsV", "Ljava/lang/String;", "k", "vuQglJb", "Landroidx/recyclerview/widget/W7Cnq5;", "dNE3s", "Landroidx/recyclerview/widget/W7Cnq5;", "concatAdapter", "Lcom/paytmbank/contactDiscovery/b0;", "i2VlO", "Lcom/paytmbank/contactDiscovery/b0;", "uvpAZ", "()Lcom/paytmbank/contactDiscovery/b0;", "jac3rpKK", "(Lcom/paytmbank/contactDiscovery/b0;)V", "viewModel", "zigsCJW", "Lc8/DrXCNOo9;", "ca3iT", "isPayAgainAdapterSet", "bBHqyf", "MY3jR", "contactdiscovery_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PBMTExperienceScanSearchActivity extends h implements JQAVH.MY3jR, Jg4Z0Io9.RFQ3AA8 {

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public boolean isPayAgainAdapterSet;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public W7Cnq5 concatAdapter;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean isContact;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public b0 viewModel;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public boolean showAllItems;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public BottomSheetBehavior bottomSheetBehavior;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public DrXCNOo9 binding;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Lazy payAgainHeaderAdapter = LazyKt.lazy(new Function0() { // from class: f8.PGzD6265
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PBMTExperienceScanSearchActivity.jLPNJQ(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lazy PBPermissionAdapter = LazyKt.lazy(new Function0() { // from class: f8.AliKj1I
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PBMTExperienceScanSearchActivity.xnFvJEz(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lazy PBScanSearchAdapter = LazyKt.lazy(new Function0() { // from class: f8.ItX6BnZf
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PBMTExperienceScanSearchActivity.iKLSkMU1(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public List gridItems = new ArrayList();

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String newPhoneNumber = "";

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[O5Z56VT6.N1vNRFSd.values().length];
            try {
                iArr[O5Z56VT6.N1vNRFSd.NEW_MOBILE_NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public LNd998w(Function1 function) {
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
    public static final class N1vNRFSd extends BottomSheetBehavior.W7Cnq5 {
        public N1vNRFSd() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onSlide(View bottomSheet, float f10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onStateChanged(View bottomSheet, int i10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            if (i10 == 3) {
                PBMTExperienceScanSearchActivity.this.a(true);
            }
            if (i10 == 4) {
                PBMTExperienceScanSearchActivity.this.a(false);
            }
            if (i10 == 4 || i10 == 5) {
                PBMTExperienceScanSearchActivity.this.finish();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements PBAlphaNumericSearchView.RFQ3AA8 {
        public int eszJ2B0a;

        public RFQ3AA8() {
        }

        @Override // com.paytmbank.contactDiscovery.widget.PBAlphaNumericSearchView.RFQ3AA8
        public void afterTextChanged(Editable editable) {
            RecyclerView.GU39Hcg adapter;
            PBMTExperienceScanSearchActivity.this.vuQglJb(StringsKt.trim((CharSequence) String.valueOf(editable)).toString());
            DrXCNOo9 drXCNOo9 = null;
            if (PBMTExperienceScanSearchActivity.this.getNewPhoneNumber().length() == 0) {
                if (PBMTExperienceScanSearchActivity.this.isContact) {
                    PBMTExperienceScanSearchActivity.this.kZTVc().q1ORKN(new ArrayList());
                    PBMTExperienceScanSearchActivity.this.kZTVc().mTWLV(PBMTExperienceScanSearchActivity.this.isContact, PBMTExperienceScanSearchActivity.this.showAllItems);
                    DrXCNOo9 drXCNOo10 = PBMTExperienceScanSearchActivity.this.binding;
                    if (drXCNOo10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        drXCNOo10 = null;
                    }
                    drXCNOo10.xINpNt2d.setVisibility(8);
                } else {
                    PBMTExperienceScanSearchActivity.this.showAllItems = false;
                    PBMTExperienceScanSearchActivity.this.kZTVc().jAM6dcNA(PBMTExperienceScanSearchActivity.this.showAllItems);
                    PBMTExperienceScanSearchActivity.this.kZTVc().q1ORKN(PBMTExperienceScanSearchActivity.this.gridItems);
                    PBMTExperienceScanSearchActivity.this.kZTVc().mTWLV(PBMTExperienceScanSearchActivity.this.isContact, PBMTExperienceScanSearchActivity.this.showAllItems);
                    PBMTExperienceScanSearchActivity pBMTExperienceScanSearchActivity = PBMTExperienceScanSearchActivity.this;
                    pBMTExperienceScanSearchActivity.b(VX4rr.eLbhX59K(pBMTExperienceScanSearchActivity));
                    DrXCNOo9 drXCNOo11 = PBMTExperienceScanSearchActivity.this.binding;
                    if (drXCNOo11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        drXCNOo11 = null;
                    }
                    drXCNOo11.xINpNt2d.setVisibility(8);
                }
            } else if (PBMTExperienceScanSearchActivity.this.isContact) {
                PBMTExperienceScanSearchActivity.this.kZTVc().q1ORKN(new ArrayList());
                PBMTExperienceScanSearchActivity.this.kZTVc().mTWLV(PBMTExperienceScanSearchActivity.this.isContact, PBMTExperienceScanSearchActivity.this.showAllItems);
            } else {
                PBMTExperienceScanSearchActivity.this.showAllItems = true;
                PBMTExperienceScanSearchActivity.this.kZTVc().jAM6dcNA(PBMTExperienceScanSearchActivity.this.showAllItems);
                PBMTExperienceScanSearchActivity.this.kZTVc().q1ORKN(PBMTExperienceScanSearchActivity.this.gridItems);
                PBMTExperienceScanSearchActivity.this.kZTVc().mTWLV(PBMTExperienceScanSearchActivity.this.isContact, PBMTExperienceScanSearchActivity.this.showAllItems);
            }
            if (PBMTExperienceScanSearchActivity.this.getNewPhoneNumber().length() != this.eszJ2B0a + 1 && PBMTExperienceScanSearchActivity.this.getNewPhoneNumber().length() != this.eszJ2B0a - 1) {
                String strEszJ2B0a = HicDZW.eszJ2B0a.eszJ2B0a(PBMTExperienceScanSearchActivity.this.getNewPhoneNumber());
                if (!Intrinsics.areEqual(strEszJ2B0a, PBMTExperienceScanSearchActivity.this.getNewPhoneNumber()) && KeEzd6Yp.aXYSYCVY(strEszJ2B0a)) {
                    DrXCNOo9 drXCNOo12 = PBMTExperienceScanSearchActivity.this.binding;
                    if (drXCNOo12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        drXCNOo12 = null;
                    }
                    EditText editText = drXCNOo12.vo5p9AUA.gmzPK.getEditText();
                    if (editText != null) {
                        editText.setText(strEszJ2B0a);
                    }
                    DrXCNOo9 drXCNOo13 = PBMTExperienceScanSearchActivity.this.binding;
                    if (drXCNOo13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        drXCNOo13 = null;
                    }
                    EditText editText2 = drXCNOo13.vo5p9AUA.gmzPK.getEditText();
                    if (editText2 != null) {
                        editText2.setSelection(strEszJ2B0a.length());
                    }
                    PBMTExperienceScanSearchActivity.this.vuQglJb(strEszJ2B0a);
                }
            }
            this.eszJ2B0a = PBMTExperienceScanSearchActivity.this.getNewPhoneNumber().length();
            try {
                if (PBMTExperienceScanSearchActivity.this.getNewPhoneNumber().length() == 0) {
                    DrXCNOo9 drXCNOo14 = PBMTExperienceScanSearchActivity.this.binding;
                    if (drXCNOo14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        drXCNOo14 = null;
                    }
                    RecyclerView recyclerView = drXCNOo14.pz7TsV;
                    if (((recyclerView == null || (adapter = recyclerView.getAdapter()) == null) ? 0 : adapter.getItemCount()) > 0) {
                        DrXCNOo9 drXCNOo15 = PBMTExperienceScanSearchActivity.this.binding;
                        if (drXCNOo15 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            drXCNOo9 = drXCNOo15;
                        }
                        RecyclerView recyclerView2 = drXCNOo9.pz7TsV;
                        if (recyclerView2 != null) {
                            recyclerView2.smoothScrollToPosition(0);
                        }
                    }
                }
            } catch (Exception e10) {
                if (e10.getMessage() == null) {
                    e10.getLocalizedMessage();
                }
            }
            PBMTExperienceScanSearchActivity pBMTExperienceScanSearchActivity2 = PBMTExperienceScanSearchActivity.this;
            pBMTExperienceScanSearchActivity2.a(pBMTExperienceScanSearchActivity2.getNewPhoneNumber(), PBMTExperienceScanSearchActivity.this.isContact);
        }
    }

    public static final void b1ifR025(PBMTExperienceScanSearchActivity pBMTExperienceScanSearchActivity) {
        BottomSheetBehavior bottomSheetBehavior = pBMTExperienceScanSearchActivity.bottomSheetBehavior;
        if (bottomSheetBehavior == null || bottomSheetBehavior.getState() != 3) {
            return;
        }
        pBMTExperienceScanSearchActivity.a(true);
    }

    public static final Unit c7YX1WU9(PBMTExperienceScanSearchActivity pBMTExperienceScanSearchActivity, Pair pair) {
        boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
        ArrayList arrayList = (ArrayList) pair.component2();
        if (zBooleanValue && arrayList.isEmpty()) {
            pBMTExperienceScanSearchActivity.pJRO5(true);
        } else if (zBooleanValue && !arrayList.isEmpty()) {
            pBMTExperienceScanSearchActivity.pJRO5(false);
            pBMTExperienceScanSearchActivity.d2pAT().rJCQt16(arrayList);
        } else if (!zBooleanValue) {
            pBMTExperienceScanSearchActivity.d2pAT().rJCQt16(arrayList);
        }
        DrXCNOo9 drXCNOo9 = null;
        if (zBooleanValue) {
            gWHlGdCk(pBMTExperienceScanSearchActivity, false, false, 2, null);
        }
        DrXCNOo9 drXCNOo10 = pBMTExperienceScanSearchActivity.binding;
        if (drXCNOo10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo10 = null;
        }
        if (drXCNOo10.vo5p9AUA.gmzPK.getText().length() > 0) {
            DrXCNOo9 drXCNOo11 = pBMTExperienceScanSearchActivity.binding;
            if (drXCNOo11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                drXCNOo9 = drXCNOo11;
            }
            pBMTExperienceScanSearchActivity.a(drXCNOo9.vo5p9AUA.gmzPK.getText(), pBMTExperienceScanSearchActivity.isContact);
        }
        return Unit.INSTANCE;
    }

    private final void dJso1() {
        DrXCNOo9 drXCNOo9 = this.binding;
        if (drXCNOo9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo9 = null;
        }
        RelativeLayout relativeLayout = drXCNOo9.vskcqLTQ;
        if (relativeLayout != null) {
            relativeLayout.setOnTouchListener(new View.OnTouchListener() { // from class: f8.GMtmhHQ
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return PBMTExperienceScanSearchActivity.qfNLGfG(this.njNibPNp, view, motionEvent);
                }
            });
        }
    }

    public static final Unit dUMDR3(PBMTExperienceScanSearchActivity pBMTExperienceScanSearchActivity, Void r10) {
        gWHlGdCk(pBMTExperienceScanSearchActivity, false, false, 2, null);
        return Unit.INSTANCE;
    }

    public static final void e6J7pX(PBMTExperienceScanSearchActivity pBMTExperienceScanSearchActivity, View view) {
        DrXCNOo9 drXCNOo9 = pBMTExperienceScanSearchActivity.binding;
        DrXCNOo9 drXCNOo10 = null;
        if (drXCNOo9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo9 = null;
        }
        drXCNOo9.vo5p9AUA.dNE3s.setVisibility(8);
        DrXCNOo9 drXCNOo11 = pBMTExperienceScanSearchActivity.binding;
        if (drXCNOo11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo11 = null;
        }
        drXCNOo11.vo5p9AUA.vskcqLTQ.setVisibility(0);
        DrXCNOo9 drXCNOo12 = pBMTExperienceScanSearchActivity.binding;
        if (drXCNOo12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo12 = null;
        }
        drXCNOo12.vo5p9AUA.bBHqyf.setVisibility(8);
        DrXCNOo9 drXCNOo13 = pBMTExperienceScanSearchActivity.binding;
        if (drXCNOo13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo13 = null;
        }
        drXCNOo13.vo5p9AUA.fdmP9GD.setVisibility(8);
        DrXCNOo9 drXCNOo14 = pBMTExperienceScanSearchActivity.binding;
        if (drXCNOo14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            drXCNOo10 = drXCNOo14;
        }
        drXCNOo10.vo5p9AUA.gmzPK.zPJpxWz();
        pBMTExperienceScanSearchActivity.isContact = true;
        pBMTExperienceScanSearchActivity.kZTVc().q1ORKN(new ArrayList());
        pBMTExperienceScanSearchActivity.kZTVc().mTWLV(pBMTExperienceScanSearchActivity.isContact, pBMTExperienceScanSearchActivity.showAllItems);
    }

    public static final void fUgw8K(PBMTExperienceScanSearchActivity pBMTExperienceScanSearchActivity, View view) {
        DrXCNOo9 drXCNOo9 = pBMTExperienceScanSearchActivity.binding;
        DrXCNOo9 drXCNOo10 = null;
        if (drXCNOo9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo9 = null;
        }
        drXCNOo9.vo5p9AUA.dNE3s.setVisibility(0);
        DrXCNOo9 drXCNOo11 = pBMTExperienceScanSearchActivity.binding;
        if (drXCNOo11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo11 = null;
        }
        drXCNOo11.vo5p9AUA.vskcqLTQ.setVisibility(8);
        DrXCNOo9 drXCNOo12 = pBMTExperienceScanSearchActivity.binding;
        if (drXCNOo12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo12 = null;
        }
        drXCNOo12.vo5p9AUA.fdmP9GD.setVisibility(0);
        DrXCNOo9 drXCNOo13 = pBMTExperienceScanSearchActivity.binding;
        if (drXCNOo13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo13 = null;
        }
        drXCNOo13.xINpNt2d.setVisibility(8);
        pBMTExperienceScanSearchActivity.isContact = false;
        pBMTExperienceScanSearchActivity.newPhoneNumber = "";
        DrXCNOo9 drXCNOo14 = pBMTExperienceScanSearchActivity.binding;
        if (drXCNOo14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo14 = null;
        }
        drXCNOo14.vo5p9AUA.gmzPK.zPJpxWz();
        DrXCNOo9 drXCNOo15 = pBMTExperienceScanSearchActivity.binding;
        if (drXCNOo15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            drXCNOo10 = drXCNOo15;
        }
        drXCNOo10.vo5p9AUA.bBHqyf.setVisibility(0);
        pBMTExperienceScanSearchActivity.kZTVc().q1ORKN(pBMTExperienceScanSearchActivity.gridItems);
        pBMTExperienceScanSearchActivity.showAllItems = false;
        pBMTExperienceScanSearchActivity.kZTVc().jAM6dcNA(pBMTExperienceScanSearchActivity.showAllItems);
        pBMTExperienceScanSearchActivity.kZTVc().mTWLV(pBMTExperienceScanSearchActivity.isContact, pBMTExperienceScanSearchActivity.showAllItems);
    }

    public static /* synthetic */ void gWHlGdCk(PBMTExperienceScanSearchActivity pBMTExperienceScanSearchActivity, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        pBMTExperienceScanSearchActivity.ivfTYNl(z10, z11);
    }

    public static final Jg4Z0Io9 iKLSkMU1(PBMTExperienceScanSearchActivity pBMTExperienceScanSearchActivity) {
        return new Jg4Z0Io9(pBMTExperienceScanSearchActivity.uvpAZ(), pBMTExperienceScanSearchActivity);
    }

    private final void j() {
        jMJwZ();
        DrXCNOo9 drXCNOo9 = this.binding;
        if (drXCNOo9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo9 = null;
        }
        RelativeLayout relativeLayout = drXCNOo9.vskcqLTQ;
        if (relativeLayout != null) {
            relativeLayout.setPadding(0, KeEzd6Yp.eszJ2B0a(16), 0, 0);
        }
    }

    public static final MY3jR jLPNJQ(PBMTExperienceScanSearchActivity pBMTExperienceScanSearchActivity) {
        return new MY3jR(pBMTExperienceScanSearchActivity.gridItems, true, pBMTExperienceScanSearchActivity, pBMTExperienceScanSearchActivity, pBMTExperienceScanSearchActivity.showAllItems, pBMTExperienceScanSearchActivity.isContact);
    }

    public static final void lMYBjm1Z(PBMTExperienceScanSearchActivity pBMTExperienceScanSearchActivity, View view) {
        pBMTExperienceScanSearchActivity.g();
    }

    public static final Unit nhkrxQ(PBMTExperienceScanSearchActivity pBMTExperienceScanSearchActivity, List list) {
        if (list != null) {
            List mutableList = CollectionsKt.toMutableList((Collection) list);
            pBMTExperienceScanSearchActivity.gridItems = mutableList;
            pBMTExperienceScanSearchActivity.aXYSYCVY(CollectionsKt.toMutableList((Collection) HicDZW.eszJ2B0a.aXYSYCVY(mutableList)));
        }
        return Unit.INSTANCE;
    }

    private final void pJRO5(boolean visibility) {
        DrXCNOo9 drXCNOo9 = null;
        if (visibility) {
            DrXCNOo9 drXCNOo10 = this.binding;
            if (drXCNOo10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                drXCNOo10 = null;
            }
            drXCNOo10.pz7TsV.setPadding(0, PxxW8Q1.eszJ2B0a(12), 0, 0);
            DrXCNOo9 drXCNOo11 = this.binding;
            if (drXCNOo11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                drXCNOo11 = null;
            }
            PBShimmerFrameLayout selfShimmerLayout = drXCNOo11.dNE3s.zYD7SXW6;
            Intrinsics.checkNotNullExpressionValue(selfShimmerLayout, "selfShimmerLayout");
            PxxW8Q1.oZ7qYn(selfShimmerLayout, false, 1, null);
            DrXCNOo9 drXCNOo12 = this.binding;
            if (drXCNOo12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                drXCNOo9 = drXCNOo12;
            }
            drXCNOo9.dNE3s.zYD7SXW6.qLLw0g();
            return;
        }
        DrXCNOo9 drXCNOo13 = this.binding;
        if (drXCNOo13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo13 = null;
        }
        PBShimmerFrameLayout selfShimmerLayout2 = drXCNOo13.dNE3s.zYD7SXW6;
        Intrinsics.checkNotNullExpressionValue(selfShimmerLayout2, "selfShimmerLayout");
        PxxW8Q1.osx7Pl0E(selfShimmerLayout2);
        DrXCNOo9 drXCNOo14 = this.binding;
        if (drXCNOo14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo14 = null;
        }
        drXCNOo14.dNE3s.zYD7SXW6.q1ORKN();
        DrXCNOo9 drXCNOo15 = this.binding;
        if (drXCNOo15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo15 = null;
        }
        drXCNOo15.pz7TsV.setPadding(0, PxxW8Q1.eszJ2B0a(12), 0, PxxW8Q1.eszJ2B0a(100));
        DrXCNOo9 drXCNOo16 = this.binding;
        if (drXCNOo16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo16 = null;
        }
        RecyclerView rvSearchList = drXCNOo16.pz7TsV;
        Intrinsics.checkNotNullExpressionValue(rvSearchList, "rvSearchList");
        PxxW8Q1.oZ7qYn(rvSearchList, false, 1, null);
    }

    public static final Unit qLTwSRg(PBMTExperienceScanSearchActivity pBMTExperienceScanSearchActivity, Void r10) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts(SFMiYa.KEY_PACKAGE, pBMTExperienceScanSearchActivity.getPackageName(), null));
        pBMTExperienceScanSearchActivity.startActivityForResult(intent, 101);
        return Unit.INSTANCE;
    }

    public static final void qOG2riO(PBMTExperienceScanSearchActivity pBMTExperienceScanSearchActivity) {
        Rect rect = new Rect();
        DrXCNOo9 drXCNOo9 = pBMTExperienceScanSearchActivity.binding;
        DrXCNOo9 drXCNOo10 = null;
        if (drXCNOo9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo9 = null;
        }
        drXCNOo9.fdmP9GD.getWindowVisibleDisplayFrame(rect);
        DrXCNOo9 drXCNOo11 = pBMTExperienceScanSearchActivity.binding;
        if (drXCNOo11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo11 = null;
        }
        int height = drXCNOo11.fdmP9GD.getRootView().getHeight();
        if (height - rect.bottom > ((double) height) * 0.15d) {
            DrXCNOo9 drXCNOo12 = pBMTExperienceScanSearchActivity.binding;
            if (drXCNOo12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                drXCNOo10 = drXCNOo12;
            }
            drXCNOo10.gmzPK.setVisibility(8);
            return;
        }
        DrXCNOo9 drXCNOo13 = pBMTExperienceScanSearchActivity.binding;
        if (drXCNOo13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            drXCNOo10 = drXCNOo13;
        }
        drXCNOo10.gmzPK.setVisibility(0);
    }

    public static final boolean qfNLGfG(PBMTExperienceScanSearchActivity pBMTExperienceScanSearchActivity, View view, MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() != 4) {
            return false;
        }
        pBMTExperienceScanSearchActivity.finish();
        return true;
    }

    public static final void rIHX3(PBMTExperienceScanSearchActivity pBMTExperienceScanSearchActivity, View view) {
        pBMTExperienceScanSearchActivity.finish();
    }

    public static final void rpQQ1bZ(PBMTExperienceScanSearchActivity pBMTExperienceScanSearchActivity, View view) {
        pBMTExperienceScanSearchActivity.h();
    }

    private final void s() {
        Boolean boolLLajV96G = uvpAZ().lLajV96G();
        DrXCNOo9 drXCNOo9 = this.binding;
        DrXCNOo9 drXCNOo10 = null;
        if (drXCNOo9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo9 = null;
        }
        PBAlphaNumericSearchView etSearch = drXCNOo9.vo5p9AUA.gmzPK;
        Intrinsics.checkNotNullExpressionValue(etSearch, "etSearch");
        njNibPNp(boolLLajV96G, etSearch);
        DrXCNOo9 drXCNOo11 = this.binding;
        if (drXCNOo11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo11 = null;
        }
        drXCNOo11.vo5p9AUA.gmzPK.setHint(getString(CWlPQz9u.bank_contact_et_hint_scan_search));
        DrXCNOo9 drXCNOo12 = this.binding;
        if (drXCNOo12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo12 = null;
        }
        drXCNOo12.vo5p9AUA.gmzPK.setInputTypeDefault(PBAlphaNumericSearchView.MY3jR.NUMERIC);
        DrXCNOo9 drXCNOo13 = this.binding;
        if (drXCNOo13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            drXCNOo10 = drXCNOo13;
        }
        drXCNOo10.vo5p9AUA.gmzPK.zDWsfFRp(new RFQ3AA8());
    }

    public static final Unit sRtu3PUY(PBMTExperienceScanSearchActivity pBMTExperienceScanSearchActivity, EzDLb ezDLb) {
        if (ezDLb != null) {
            tEbMphw(pBMTExperienceScanSearchActivity, pBMTExperienceScanSearchActivity, ezDLb.aXYSYCVY(), ezDLb.eszJ2B0a(), false, false, null, "Okay, Got It", null, null, null, null, null, null, 8120, null);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void tEbMphw(PBMTExperienceScanSearchActivity pBMTExperienceScanSearchActivity, Activity activity, String str, String str2, boolean z10, boolean z11, String str3, String str4, String str5, PNhZ1c.RFQ3AA8 rfq3aa8, PNhZ1c.MY3jR mY3jR, PNhZ1c.AAnYcst aAnYcst, DialogInterface.OnCancelListener onCancelListener, DialogInterface.OnDismissListener onDismissListener, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        pBMTExperienceScanSearchActivity.unpHX(activity, str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? false : z10, (i10 & 16) == 0 ? z11 : false, (i10 & 32) != 0 ? null : str3, (i10 & 64) != 0 ? null : str4, (i10 & 128) != 0 ? null : str5, (i10 & 256) != 0 ? null : rfq3aa8, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : mY3jR, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : aAnYcst, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : onCancelListener, (i10 & 4096) != 0 ? null : onDismissListener);
    }

    private final void u() {
        BottomSheetBehavior bottomSheetBehavior = this.bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setBottomSheetCallback(new N1vNRFSd());
        }
    }

    public static final Unit utI2b6(PBMTExperienceScanSearchActivity pBMTExperienceScanSearchActivity, Pair pair) {
        pBMTExperienceScanSearchActivity.jjhZYMmG((ContactDetail) pair.getFirst(), (String) pair.getSecond());
        return Unit.INSTANCE;
    }

    private final void v8p4FNN() {
        uvpAZ().nTsRtF9().observe(this, new LNd998w(new Function1() { // from class: f8.ZKBAd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PBMTExperienceScanSearchActivity.sRtu3PUY(this.njNibPNp, (EzDLb) obj);
            }
        }));
        uvpAZ().m8rcW6().observe(this, new LNd998w(new Function1() { // from class: f8.EY5bX
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PBMTExperienceScanSearchActivity.nhkrxQ(this.njNibPNp, (List) obj);
            }
        }));
        uvpAZ().rOicYIrx().observe(this, new LNd998w(new Function1() { // from class: f8.Qq2TyU2J
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PBMTExperienceScanSearchActivity.c7YX1WU9(this.njNibPNp, (Pair) obj);
            }
        }));
        uvpAZ().dQccS3().observe(this, new LNd998w(new Function1() { // from class: f8.AfGFIA
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PBMTExperienceScanSearchActivity.utI2b6(this.njNibPNp, (Pair) obj);
            }
        }));
        uvpAZ().aaT6EaG().observe(this, new LNd998w(new Function1() { // from class: f8.NUIvmoc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PBMTExperienceScanSearchActivity.qLTwSRg(this.njNibPNp, (Void) obj);
            }
        }));
        uvpAZ().xaBTL6e().observe(this, new LNd998w(new Function1() { // from class: f8.O5Z56VT6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PBMTExperienceScanSearchActivity.dUMDR3(this.njNibPNp, (Void) obj);
            }
        }));
        uvpAZ().rGuJugJ().observe(this, new LNd998w(new Function1() { // from class: f8.AXWzg4r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PBMTExperienceScanSearchActivity.ytgMq(this.njNibPNp, (CTABean) obj);
            }
        }));
    }

    public static final void vzUOf(PBMTExperienceScanSearchActivity pBMTExperienceScanSearchActivity, View view) {
        ContactInterface contactInterfaceAXYSYCVY;
        if (pBMTExperienceScanSearchActivity.newPhoneNumber.length() <= 0 || (contactInterfaceAXYSYCVY = PxxW8Q1.aXYSYCVY()) == null) {
            return;
        }
        ContactDetail contactDetail = new ContactDetail("", null, null, null, null, null, pBMTExperienceScanSearchActivity.newPhoneNumber, 0, null, null, null, 1982, null);
        contactDetail.setDisplayProfileHex("#00b8f5");
        Unit unit = Unit.INSTANCE;
        contactInterfaceAXYSYCVY.startMoneyTransferActivityForResult(pBMTExperienceScanSearchActivity, contactDetail, -1);
    }

    public static final AXWzg4r xnFvJEz(PBMTExperienceScanSearchActivity pBMTExperienceScanSearchActivity) {
        return new AXWzg4r(new MTTopViewBean(false, false), pBMTExperienceScanSearchActivity.uvpAZ());
    }

    public static final Unit ytgMq(PBMTExperienceScanSearchActivity pBMTExperienceScanSearchActivity, CTABean it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (AAnYcst.eszJ2B0a[it2.getCtaID().ordinal()] == 1) {
            Intent intentELbhX59K = O5Z56VT6.eLbhX59K(O5Z56VT6.eszJ2B0a, pBMTExperienceScanSearchActivity, O5Z56VT6.RFQ3AA8.SEND_MONEY_TO_MOBILE.b(), false, 4, null);
            intentELbhX59K.putExtra("flowType", U080F.SCAN.b());
            intentELbhX59K.putExtra("scannerDeeplinkP2MTParams", pBMTExperienceScanSearchActivity.uvpAZ().hdY4U1I());
            pBMTExperienceScanSearchActivity.startActivity(intentELbhX59K);
        }
        return Unit.INSTANCE;
    }

    public final void a(String text, boolean isContact) {
        JQAVH jqavhRjljd6i;
        try {
            d2pAT().oyaOvpOs(this, text);
            if (!isContact && (jqavhRjljd6i = kZTVc().rjljd6i()) != null) {
                jqavhRjljd6i.q1ORKN(text, this.gridItems);
            }
        } catch (Exception e10) {
            if (e10.getMessage() == null) {
                e10.getLocalizedMessage();
            }
        }
        if (text.length() == 0) {
            getWindow().setSoftInputMode(37);
        } else {
            getWindow().setSoftInputMode(16);
        }
    }

    public final void aXYSYCVY(List gridItemsList) {
        if (this.isPayAgainAdapterSet) {
            kZTVc().q1ORKN(gridItemsList);
            kZTVc().notifyDataSetChanged();
            return;
        }
        kZTVc().q1ORKN(gridItemsList);
        kZTVc().rJCQt16(true);
        kZTVc().zPJpxWz(this);
        kZTVc().qLLw0g(this);
        kZTVc().jAM6dcNA(this.showAllItems);
        kZTVc().uTIfLNK0(this.isContact);
        this.isPayAgainAdapterSet = true;
    }

    public final void b(boolean hasPermission) {
        this.concatAdapter = hasPermission ? new W7Cnq5(kZTVc(), d2pAT()) : new W7Cnq5(kZTVc(), x1WJE9FH());
        DrXCNOo9 drXCNOo9 = this.binding;
        W7Cnq5 w7Cnq5 = null;
        if (drXCNOo9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo9 = null;
        }
        RecyclerView recyclerView = drXCNOo9.pz7TsV;
        W7Cnq5 w7Cnq6 = this.concatAdapter;
        if (w7Cnq6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("concatAdapter");
        } else {
            w7Cnq5 = w7Cnq6;
        }
        recyclerView.setAdapter(w7Cnq5);
    }

    public final Jg4Z0Io9 d2pAT() {
        return (Jg4Z0Io9) this.PBScanSearchAdapter.getValue();
    }

    public final boolean e(String number) throws IOException {
        Intrinsics.checkNotNullParameter(number, "number");
        StringBuilder sb2 = new StringBuilder();
        int length = number.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = number.charAt(i10);
            if (Character.isDigit(cCharAt)) {
                sb2.append(cCharAt);
            }
        }
        String string = sb2.toString();
        if (StringsKt.startsWith$default(string, "91", false, 2, (Object) null) && (string.length() == 12 || string.length() == 13)) {
            string = string.substring(2);
            Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
        } else if (StringsKt.startsWith$default(string, "0", false, 2, (Object) null) && string.length() == 11) {
            string = string.substring(1);
            Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
        } else if (string.length() != 10) {
            string = "";
        }
        return string.length() == 10 && new Regex("^[6-9][0-9]{9}$").matches(string);
    }

    @Override // com.paytmbank.contactDiscovery.h
    public Gyx10a fdmP9GD() {
        return Gyx10a.SCAN;
    }

    @Override // com.paytmbank.contactDiscovery.JQAVH.MY3jR
    public void gGesuy64(int position, XbU7b data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String strAXYSYCVY = data.aXYSYCVY();
        ContactInterface contactInterfaceAXYSYCVY = PxxW8Q1.aXYSYCVY();
        if (contactInterfaceAXYSYCVY != null) {
            ContactDetail contactDetail = new ContactDetail(data.ivfTYNl(), null, null, null, null, null, data.zDWsfFRp(), 0, null, null, null, 1982, null);
            contactDetail.setDisplayProfileHex(strAXYSYCVY);
            Unit unit = Unit.INSTANCE;
            contactInterfaceAXYSYCVY.startMoneyTransferActivityForResult(this, contactDetail, -1);
        }
    }

    public final void ivfTYNl(boolean fetchContacts, boolean isAfterGrantPermission) {
        if (fc6oya3h.RFQ3AA8.eszJ2B0a(this, "android.permission.READ_CONTACTS") != 0) {
            requestPermissions(new String[]{"android.permission.READ_CONTACTS"}, 1);
            return;
        }
        if (!fetchContacts) {
            b(VX4rr.eLbhX59K(this));
            W7Cnq5 w7Cnq5 = this.concatAdapter;
            if (w7Cnq5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("concatAdapter");
                w7Cnq5 = null;
            }
            w7Cnq5.notifyDataSetChanged();
        }
        if (fetchContacts) {
            pJRO5(true);
            uvpAZ().mO2eijT(true, isAfterGrantPermission);
        }
    }

    public final int jMJwZ() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public final void jac3rpKK(b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "<set-?>");
        this.viewModel = b0Var;
    }

    public final void jjhZYMmG(ContactDetail contactDetail, String methodCalledFrom) {
        if (contactDetail == null) {
            ContactInterface contactInterfaceAXYSYCVY = PxxW8Q1.aXYSYCVY();
            if (contactInterfaceAXYSYCVY != null) {
                contactInterfaceAXYSYCVY.sendHawkeyeCustomMessage(this, "error_refid", SFMiYa.CONTACT_MSG, methodCalledFrom + " > pojo is null", PBCommonNetworkCall.VerticalId.PB_CONTACT_DISCOVERY);
                return;
            }
            return;
        }
        String primaryPhoneNumber = contactDetail.getPrimaryPhoneNumber();
        if (primaryPhoneNumber != null && !StringsKt.isBlank(primaryPhoneNumber)) {
            ContactInterface contactInterfaceAXYSYCVY2 = PxxW8Q1.aXYSYCVY();
            if (contactInterfaceAXYSYCVY2 != null) {
                contactInterfaceAXYSYCVY2.startMoneyTransferActivityForResult(this, contactDetail, -1);
                return;
            }
            return;
        }
        ContactInterface contactInterfaceAXYSYCVY3 = PxxW8Q1.aXYSYCVY();
        if (contactInterfaceAXYSYCVY3 != null) {
            contactInterfaceAXYSYCVY3.sendHawkeyeCustomMessage(this, "error_refid", SFMiYa.CONTACT_MSG, methodCalledFrom + " > primaryPhoneNumber is null or empty", PBCommonNetworkCall.VerticalId.PB_CONTACT_DISCOVERY);
        }
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getNewPhoneNumber() {
        return this.newPhoneNumber;
    }

    public final MY3jR kZTVc() {
        return (MY3jR) this.payAgainHeaderAdapter.getValue();
    }

    @Override // com.paytmbank.contactDiscovery.S, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 101) {
            if (fc6oya3h.RFQ3AA8.eszJ2B0a(this, "android.permission.READ_CONTACTS") != 0) {
                return;
            }
            pJRO5(true);
            b0.p5ixf7A(uvpAZ(), true, false, 2, null);
            return;
        }
        if (requestCode == 501) {
            d2pAT().zPJpxWz(this, p());
        } else if (requestCode == 3118 && resultCode == -1) {
            h();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(QChIE25g.pb_do_not_move, QChIE25g.pb_wallet_bottom_down);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        DrXCNOo9 drXCNOo9AXYSYCVY = DrXCNOo9.aXYSYCVY(getLayoutInflater());
        this.binding = drXCNOo9AXYSYCVY;
        if (drXCNOo9AXYSYCVY == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo9AXYSYCVY = null;
        }
        setContentView(drXCNOo9AXYSYCVY.getRoot());
        WalletAPIManager.INSTANCE.init(this);
        DrXCNOo9 drXCNOo9 = this.binding;
        if (drXCNOo9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo9 = null;
        }
        drXCNOo9.fdmP9GD.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: f8.Gyx10a
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                PBMTExperienceScanSearchActivity.qOG2riO(this.njNibPNp);
            }
        });
        DrXCNOo9 drXCNOo10 = this.binding;
        if (drXCNOo10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo10 = null;
        }
        this.bottomSheetBehavior = BottomSheetBehavior.from(drXCNOo10.vskcqLTQ);
        DrXCNOo9 drXCNOo11 = this.binding;
        if (drXCNOo11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo11 = null;
        }
        drXCNOo11.vskcqLTQ.postDelayed(new Runnable() { // from class: f8.IMpOqqn
            @Override // java.lang.Runnable
            public final void run() {
                PBMTExperienceScanSearchActivity.b1ifR025(this.njNibPNp);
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
        dJso1();
        u();
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        jac3rpKK((b0) new KpPYc30(this, new Bv3FS(application)).eszJ2B0a(b0.class));
        uvpAZ().zY0gbzI();
        uvpAZ().hOufK();
        uvpAZ().i8UtiT(getIntent());
        uvpAZ().wsnPLH("mt_p2p_search_screen_loaded", Lx1jI.SEARCH_PAGE.b(), O5Z56VT6.eszJ2B0a.zDWsfFRp(uvpAZ().lRish()));
        xcLzV();
        s();
        v8p4FNN();
        pJRO5(false);
        b0.p5ixf7A(uvpAZ(), uvpAZ().vtWRdB6(), false, 2, null);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (requestCode == 1) {
            if (VX4rr.q1ORKN(grantResults)) {
                uvpAZ().wsnPLH("allow_contact_access_clicked", Lx1jI.SEARCH_PAGE.b(), "permission_granted");
                ivfTYNl(true, true);
            } else {
                uvpAZ().wsnPLH("allow_contact_access_clicked", Lx1jI.SEARCH_PAGE.b(), SFMiYa.WEEX_GPS_STATUS_CODE_PERMISSION_DENIED);
                if (!ypmo8tp.AAnYcst.eTQUrp(this, "android.permission.READ_CONTACTS") && Intrinsics.areEqual(kbvYIwF(), Boolean.TRUE)) {
                    uvpAZ().rJZoEBN();
                    W7Cnq5 w7Cnq5 = this.concatAdapter;
                    if (w7Cnq5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("concatAdapter");
                        w7Cnq5 = null;
                    }
                    w7Cnq5.notifyDataSetChanged();
                }
            }
        }
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        BottomSheetBehavior bottomSheetBehavior = this.bottomSheetBehavior;
        if (bottomSheetBehavior != null && bottomSheetBehavior.getState() == 3) {
            a(true);
        }
        if (d2pAT().getItemCount() > 0) {
            d2pAT().notifyItemChanged(0);
        }
    }

    public final String p() {
        Editable text;
        String string;
        DrXCNOo9 drXCNOo9 = this.binding;
        if (drXCNOo9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo9 = null;
        }
        EditText editText = drXCNOo9.vo5p9AUA.gmzPK.getEditText();
        return (editText == null || (text = editText.getText()) == null || (string = text.toString()) == null) ? "" : string;
    }

    public final String t6vEnjR(String input) throws IOException {
        Intrinsics.checkNotNullParameter(input, "input");
        StringBuilder sb2 = new StringBuilder();
        int length = input.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = input.charAt(i10);
            if (Character.isDigit(cCharAt)) {
                sb2.append(cCharAt);
            }
        }
        String string = sb2.toString();
        if (string.length() == 12 && StringsKt.startsWith$default(string, "91", false, 2, (Object) null)) {
            string = string.substring(2);
            Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
        } else {
            if (string.length() != 11 || !StringsKt.startsWith$default(string, "0", false, 2, (Object) null)) {
                if (string.length() == 10) {
                }
            }
            string = string.substring(1);
            Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
        }
        return CollectionsKt.listOf((Object[]) new Character[]{'6', '7', '8', '9'}).contains(Character.valueOf(string.charAt(0))) ? string : "";
    }

    public final void unpHX(Activity context, String title, String message, boolean isCancelable, boolean isTomatoMode, String positiveButtonText, String neutralButtonText, String negativeButtonText, PNhZ1c.RFQ3AA8 onDialogPositiveClickListener, PNhZ1c.MY3jR onDialogNegativeClickListener, PNhZ1c.AAnYcst onDialogNeutralClickListener, DialogInterface.OnCancelListener onDialogCancelListener, DialogInterface.OnDismissListener onDialogDismissListener) {
        PNhZ1c pNhZ1c = new PNhZ1c();
        if (isFinishing()) {
            return;
        }
        pNhZ1c.zDWsfFRp(context, title, message, isCancelable, isTomatoMode, positiveButtonText, neutralButtonText, negativeButtonText, onDialogPositiveClickListener, onDialogNegativeClickListener, onDialogNeutralClickListener, onDialogCancelListener, onDialogDismissListener);
    }

    public final b0 uvpAZ() {
        b0 b0Var = this.viewModel;
        if (b0Var != null) {
            return b0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void vuQglJb(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.newPhoneNumber = str;
    }

    public final AXWzg4r x1WJE9FH() {
        return (AXWzg4r) this.PBPermissionAdapter.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0037, code lost:
    
        if (com.paytmbank.contactDiscovery.HicDZW.eszJ2B0a.eLbhX59K(r14) != false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void xDFeab8G(boolean r12, boolean r13, java.lang.String r14, p072c8.DrXCNOo9 r15) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 594
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytmbank.contactDiscovery.p2pDiscovery.activities.PBMTExperienceScanSearchActivity.xDFeab8G(boolean, boolean, java.lang.String, c8.DrXCNOo9):void");
    }

    @Override // com.paytmbank.contactDiscovery.h
    public String xINpNt2d() {
        return uvpAZ().cS1hSU();
    }

    public final void xcLzV() {
        DrXCNOo9 drXCNOo9 = this.binding;
        DrXCNOo9 drXCNOo10 = null;
        if (drXCNOo9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo9 = null;
        }
        drXCNOo9.pz7TsV.setLayoutManager(new LinearLayoutManager(this));
        d2pAT().uTIfLNK0(uvpAZ());
        d2pAT().mTWLV(this);
        DrXCNOo9 drXCNOo11 = this.binding;
        if (drXCNOo11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo11 = null;
        }
        drXCNOo11.pz7TsV.setAdapter(d2pAT());
        DrXCNOo9 drXCNOo12 = this.binding;
        if (drXCNOo12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo12 = null;
        }
        RelativeLayout relativeLayout = drXCNOo12.vskcqLTQ;
        DrXCNOo9 drXCNOo13 = this.binding;
        if (drXCNOo13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo13 = null;
        }
        ConstraintLayout root = drXCNOo13.vo5p9AUA.getRoot();
        DrXCNOo9 drXCNOo14 = this.binding;
        if (drXCNOo14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo14 = null;
        }
        vo5p9AUA(relativeLayout, root, drXCNOo14.pz7TsV);
        DrXCNOo9 drXCNOo15 = this.binding;
        if (drXCNOo15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo15 = null;
        }
        drXCNOo15.vo5p9AUA.xnFvJEz.setOnClickListener(new View.OnClickListener() { // from class: f8.JmXmcSi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PBMTExperienceScanSearchActivity.lMYBjm1Z(this.njNibPNp, view);
            }
        });
        DrXCNOo9 drXCNOo16 = this.binding;
        if (drXCNOo16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo16 = null;
        }
        drXCNOo16.vo5p9AUA.cOkM2.setOnClickListener(new View.OnClickListener() { // from class: f8.Jg4Z0Io9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PBMTExperienceScanSearchActivity.rpQQ1bZ(this.njNibPNp, view);
            }
        });
        DrXCNOo9 drXCNOo17 = this.binding;
        if (drXCNOo17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo17 = null;
        }
        drXCNOo17.vo5p9AUA.dNE3s.setOnClickListener(new View.OnClickListener() { // from class: f8.XR9Xco
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PBMTExperienceScanSearchActivity.e6J7pX(this.njNibPNp, view);
            }
        });
        DrXCNOo9 drXCNOo18 = this.binding;
        if (drXCNOo18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo18 = null;
        }
        drXCNOo18.vo5p9AUA.vskcqLTQ.setOnClickListener(new View.OnClickListener() { // from class: f8.H8UuVVi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PBMTExperienceScanSearchActivity.fUgw8K(this.njNibPNp, view);
            }
        });
        DrXCNOo9 drXCNOo19 = this.binding;
        if (drXCNOo19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            drXCNOo19 = null;
        }
        drXCNOo19.xINpNt2d.setOnClickListener(new View.OnClickListener() { // from class: f8.LksRT6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PBMTExperienceScanSearchActivity.vzUOf(this.njNibPNp, view);
            }
        });
        DrXCNOo9 drXCNOo20 = this.binding;
        if (drXCNOo20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            drXCNOo10 = drXCNOo20;
        }
        drXCNOo10.vo5p9AUA.fdmP9GD.setOnClickListener(new View.OnClickListener() { // from class: f8.RkdvoZ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PBMTExperienceScanSearchActivity.rIHX3(this.njNibPNp, view);
            }
        });
        b(VX4rr.eLbhX59K(this));
    }

    @Override // com.paytmbank.contactDiscovery.JQAVH.MY3jR, com.paytmbank.contactDiscovery.Jg4Z0Io9.RFQ3AA8
    public void b(String adapterType) throws IOException {
        ArrayList arrayList;
        ArrayList arrayListZPJpxWz;
        Intrinsics.checkNotNullParameter(adapterType, "adapterType");
        kZTVc().q1ORKN(this.gridItems);
        JQAVH jqavhRjljd6i = kZTVc().rjljd6i();
        DrXCNOo9 drXCNOo9 = null;
        Boolean boolValueOf = (jqavhRjljd6i == null || (arrayListZPJpxWz = jqavhRjljd6i.zPJpxWz()) == null) ? null : Boolean.valueOf(arrayListZPJpxWz.isEmpty());
        boolean zIsEmpty = d2pAT().rjljd6i().isEmpty();
        MY3jR mY3jRKZTVc = kZTVc();
        JQAVH jqavhRjljd6i2 = kZTVc().rjljd6i();
        if (jqavhRjljd6i2 == null || (arrayList = jqavhRjljd6i2.zPJpxWz()) == null) {
            arrayList = new ArrayList();
        }
        mY3jRKZTVc.q1ORKN(arrayList);
        kZTVc().notifyDataSetChanged();
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            String str = this.newPhoneNumber;
            DrXCNOo9 drXCNOo10 = this.binding;
            if (drXCNOo10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                drXCNOo9 = drXCNOo10;
            }
            xDFeab8G(zBooleanValue, zIsEmpty, str, drXCNOo9);
        }
    }

    @Override // com.paytmbank.contactDiscovery.JQAVH.MY3jR
    public void a() {
        this.showAllItems = true;
        kZTVc().jAM6dcNA(this.showAllItems);
        kZTVc().mTWLV(this.isContact, this.showAllItems);
        W7Cnq5 w7Cnq5 = this.concatAdapter;
        if (w7Cnq5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("concatAdapter");
            w7Cnq5 = null;
        }
        w7Cnq5.notifyDataSetChanged();
    }

    @Override // com.paytmbank.contactDiscovery.JQAVH.MY3jR, com.paytmbank.contactDiscovery.Jg4Z0Io9.RFQ3AA8
    public void a(String adapterType) throws IOException {
        ArrayList arrayListZPJpxWz;
        Intrinsics.checkNotNullParameter(adapterType, "adapterType");
        JQAVH jqavhRjljd6i = kZTVc().rjljd6i();
        DrXCNOo9 drXCNOo9 = null;
        Boolean boolValueOf = (jqavhRjljd6i == null || (arrayListZPJpxWz = jqavhRjljd6i.zPJpxWz()) == null) ? null : Boolean.valueOf(arrayListZPJpxWz.isEmpty());
        boolean zIsEmpty = d2pAT().rjljd6i().isEmpty();
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            String str = this.newPhoneNumber;
            DrXCNOo9 drXCNOo10 = this.binding;
            if (drXCNOo10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                drXCNOo9 = drXCNOo10;
            }
            xDFeab8G(zBooleanValue, zIsEmpty, str, drXCNOo9);
        }
    }
}
