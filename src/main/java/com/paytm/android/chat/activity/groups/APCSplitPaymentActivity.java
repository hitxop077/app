package com.paytm.android.chat.activity.groups;

import B2.GroupsCoverImage;
import android.app.Activity;
import android.content.Intent;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.D4KLUvX;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;
import com.paytm.android.chat.activity.ChatSearchActivity;
import com.paytm.android.chat.base.APCBaseActivity;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.viewmodels.ANdw3bYe;
import com.paytm.android.chat.viewmodels.VPCSplitPaymentVM;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.utility.RoboTextView;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;
import net.one97.paytm.scanner.models.QrScanSessionLogger;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 ¹\u00012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u00020\u00052\b\u0012\u0004\u0012\u00020\u00070\u0006:\u0002º\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\tJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\tJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\tJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\tJ\u000f\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\tJ\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u0019J\u0019\u0010\u001f\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010\tJ\u0017\u0010$\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u0016H\u0002¢\u0006\u0004\b'\u0010\u0019J\u000f\u0010(\u001a\u00020\nH\u0002¢\u0006\u0004\b(\u0010\tJ\u000f\u0010)\u001a\u00020\nH\u0002¢\u0006\u0004\b)\u0010\tJ\u0017\u0010+\u001a\u00020\n2\u0006\u0010*\u001a\u00020\u0011H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\n2\u0006\u0010-\u001a\u00020\u0016H\u0002¢\u0006\u0004\b.\u0010\u0019J\u000f\u0010/\u001a\u00020\nH\u0002¢\u0006\u0004\b/\u0010\tJ\u000f\u00100\u001a\u00020\nH\u0002¢\u0006\u0004\b0\u0010\tJ!\u00104\u001a\u00020\n2\u0006\u00101\u001a\u00020\u001d2\b\b\u0002\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\nH\u0014¢\u0006\u0004\b6\u0010\tJ\u000f\u00107\u001a\u00020\nH\u0014¢\u0006\u0004\b7\u0010\tJ\u000f\u00108\u001a\u00020\nH\u0014¢\u0006\u0004\b8\u0010\tJ\u000f\u00109\u001a\u00020\nH\u0014¢\u0006\u0004\b9\u0010\tJ\u000f\u0010:\u001a\u00020\nH\u0014¢\u0006\u0004\b:\u0010\tJ\u0017\u0010=\u001a\u00020\u00162\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\nH\u0016¢\u0006\u0004\b?\u0010\tJ\u0017\u0010A\u001a\u00020\n2\u0006\u0010@\u001a\u00020\u0004H\u0014¢\u0006\u0004\bA\u0010BJ\u0017\u0010E\u001a\u00020\u00162\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010I\u001a\u00020\n2\u0006\u0010H\u001a\u00020GH\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u0007H\u0016¢\u0006\u0004\bK\u0010LR\u001b\u0010Q\u001a\u00020\u00028TX\u0094\u0084\u0002¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\"\u0010Y\u001a\u00020R8\u0010@\u0010X\u0091.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010`\u001a\u00020Z8\u0010@\u0010X\u0091.¢\u0006\u0012\n\u0004\b7\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010h\u001a\u00020a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u0010p\u001a\u00020i8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\"\u0010x\u001a\u00020q8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR\u001b\u0010|\u001a\u00020\u00038TX\u0094\u0084\u0002¢\u0006\f\n\u0004\by\u0010N\u001a\u0004\bz\u0010{R&\u0010\u0083\u0001\u001a\u00020}8\u0006@\u0006X\u0086.¢\u0006\u0015\n\u0004\b8\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001c\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R*\u0010\u008f\u0001\u001a\u00030\u0088\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001a\u0010\u0093\u0001\u001a\u00030\u0090\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R*\u0010\u009b\u0001\u001a\u00030\u0094\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R \u0010 \u0001\u001a\u00030\u009c\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u009d\u0001\u0010N\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R*\u0010¨\u0001\u001a\u00030¡\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R*\u0010°\u0001\u001a\u00030©\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\bª\u0001\u0010«\u0001\u001a\u0006\b¬\u0001\u0010\u00ad\u0001\"\u0006\b®\u0001\u0010¯\u0001R*\u0010¸\u0001\u001a\u00030±\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b²\u0001\u0010³\u0001\u001a\u0006\b´\u0001\u0010µ\u0001\"\u0006\b¶\u0001\u0010·\u0001¨\u0006»\u0001"}, d2 = {"Lcom/paytm/android/chat/activity/groups/APCSplitPaymentActivity;", "Lcom/paytm/android/chat/base/APCBaseActivity;", "LM2/W7Cnq5;", "Lcom/paytm/android/chat/viewmodels/VPCSplitPaymentVM;", "LY2/ItX6BnZf;", "Lg2/Bv3FS$AAnYcst;", "Lcom/paytm/android/chat/base/Lx1jI;", "Lcom/paytm/android/chat/viewmodels/ANdw3bYe;", "<init>", "()V", "", "hbAvDA5", "yfybksym", "h8vFiYqL", "ekiPo", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "", "jbJcSKo", "(Landroid/content/Intent;)I", "oXeC8", "z8FYmQ", "", "isVisible", "oBgel", "(Z)V", "zECWbFJ", "isFocusable", "mEx3H", "", "cause", "v8p4FNN", "(Ljava/lang/String;)V", "lF33E", "", "updatedRemainingAmount", "kizXFy", "(D)V", "isGroupExist", "rnrPz2FW", "jMJwZ", "d2pAT", "editedMemberCount", "pWVfDNv", "(I)V", "isEnabled", "x1WJE9FH", "qH1ZRC", "uvpAZ", "message", "Lcom/paytm/android/chat/utils/UjGBKKw;", p497q7.SFMiYa.INSURANCE_VARIENT, "zQo6G", "(Ljava/lang/String;Lcom/paytm/android/chat/utils/UjGBKKw;)V", "dUMDR3", "sRtu3PUY", "nhkrxQ", "onStart", "onStop", "Landroid/view/MenuItem;", TooltipItemAddressModel.TYPE_ITEM, "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "onBackPressed", "state", "ut8kMkOs", "(LY2/ItX6BnZf;)V", "Landroid/view/MotionEvent;", "ev", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "Lh2/TPlO3;", PaytmDbTables$ContactLogColumns.USER, "rCZ0V", "(Lh2/TPlO3;)V", "loUCr", "()Lcom/paytm/android/chat/viewmodels/ANdw3bYe;", "xnFvJEz", "Lkotlin/Lazy;", "sKXAQ1t", "()LM2/W7Cnq5;", "binding", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "cOkM2", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "gmzPK", "()Lcom/paytm/android/chat/managers/syncing/MY3jR;", "setSyncManager$imsdk_release", "(Lcom/paytm/android/chat/managers/syncing/MY3jR;)V", "syncManager", "Lcom/paytm/android/chat/contact/GU39Hcg;", "Lcom/paytm/android/chat/contact/GU39Hcg;", "vo5p9AUA", "()Lcom/paytm/android/chat/contact/GU39Hcg;", "setContactsManager$imsdk_release", "(Lcom/paytm/android/chat/contact/GU39Hcg;)V", "contactsManager", "Lcom/paytm/android/chat/GU39Hcg;", "ytgMq", "Lcom/paytm/android/chat/GU39Hcg;", "pnM8H", "()Lcom/paytm/android/chat/GU39Hcg;", "setGenericChatInteractionHelper", "(Lcom/paytm/android/chat/GU39Hcg;)V", "genericChatInteractionHelper", "Le3/LNd998w;", "lw3QOa", "Le3/LNd998w;", "idA9qq", "()Le3/LNd998w;", "setUtilityUseCase", "(Le3/LNd998w;)V", "utilityUseCase", "LQ2/RFQ3AA8;", "qLTwSRg", "LQ2/RFQ3AA8;", "xcLzV", "()LQ2/RFQ3AA8;", "setAccessibilityManager", "(LQ2/RFQ3AA8;)V", "accessibilityManager", "kEFka3", "aYNvW", "()Lcom/paytm/android/chat/viewmodels/VPCSplitPaymentVM;", "viewModel", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "lCjgB6Qn", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "dxmdhl6", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "parentLayout", "Lcom/google/android/material/snackbar/Snackbar;", "gzG2nSGx", "Lcom/google/android/material/snackbar/Snackbar;", "snackbar", "Landroid/widget/Button;", "aunfN", "Landroid/widget/Button;", "gYrer6", "()Landroid/widget/Button;", "fNlKEW8", "(Landroid/widget/Button;)V", "btnContinueFloater", "LB2/RFQ3AA8;", "lxTJQA", "LB2/RFQ3AA8;", "groupCoverImages", "LR2/N1vNRFSd;", "c7YX1WU9", "LR2/N1vNRFSd;", "dJso1", "()LR2/N1vNRFSd;", "setAnalyticsManager", "(LR2/N1vNRFSd;)V", "analyticsManager", "Lg2/Jg4Z0Io9;", "unpHX", "cVesuPTl", "()Lg2/Jg4Z0Io9;", "splitAdapter", "Le2/XbU7b;", "jac3rpKK", "Le2/XbU7b;", "nQhc4EwB", "()Le2/XbU7b;", "catQJwg", "(Le2/XbU7b;)V", "bottomScrollView", "Le2/W7Cnq5;", "egwiL", "Le2/W7Cnq5;", "pShAnnp", "()Le2/W7Cnq5;", "k1LND7E1", "(Le2/W7Cnq5;)V", "collapsingToolbar", "Le2/GU39Hcg;", "hPPIn", "Le2/GU39Hcg;", "fl0uGCpi", "()Le2/GU39Hcg;", "oXxpXY", "(Le2/GU39Hcg;)V", "selectionMembersView", "tEbMphw", "MY3jR", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class APCSplitPaymentActivity extends APCBaseActivity<M2.W7Cnq5, VPCSplitPaymentVM, Y2.ItX6BnZf> implements g2.Bv3FS.AAnYcst, com.paytm.android.chat.base.Lx1jI {

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int vzUOf = 8;

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public Button btnContinueFloater;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public R2.N1vNRFSd analyticsManager;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public com.paytm.android.chat.managers.syncing.MY3jR syncManager;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public p125e2.W7Cnq5 collapsingToolbar;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public Snackbar snackbar;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public p125e2.GU39Hcg selectionMembersView;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public p125e2.XbU7b bottomScrollView;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public p126e3.LNd998w utilityUseCase;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public ConstraintLayout parentLayout;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public Q2.RFQ3AA8 accessibilityManager;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public com.paytm.android.chat.contact.GU39Hcg contactsManager;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public com.paytm.android.chat.GU39Hcg genericChatInteractionHelper;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final Lazy binding = p341l3.LNd998w.aXYSYCVY(this, RFQ3AA8.INSTANCE);

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public final Lazy viewModel = new D4KLUvX(Reflection.getOrCreateKotlinClass(VPCSplitPaymentVM.class), new com.paytm.android.chat.base.RFQ3AA8(this), new com.paytm.android.chat.base.LNd998w(this), null, 8, null);

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public GroupsCoverImage groupCoverImages = new GroupsCoverImage(null, null, null, 7, null);

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public final Lazy splitAdapter = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.activity.groups.UvR31Td
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return APCSplitPaymentActivity.ncaY0ovd();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Y2.MY3jR.values().length];
            try {
                iArr[Y2.MY3jR.ACTION_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Y2.MY3jR.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Y2.MY3jR.ACTION_COMPLETED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.chat.activity.groups.APCSplitPaymentActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY(Activity activity, boolean z10, boolean z11, String channelUrl, String str, String str2, String str3, Q5YIo source, String externalSource) {
            Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(externalSource, "externalSource");
            if (activity != null) {
                Intent intent = new Intent(activity, (Class<?>) APCSplitPaymentActivity.class);
                intent.putExtra("chat_key_group_channel_url", channelUrl);
                intent.putExtra("chat_key_group_name", str);
                intent.putExtra("chat_key_split_name", str2);
                intent.putExtra("chat_key_split_amount", str3);
                intent.putExtra("CHAT_IS_PAID_BY_YOU", z10);
                intent.putExtra("CHAT_CAN_SPLIT_NAME", z11);
                intent.putExtra("chat_key_split_external_source", externalSource);
                intent.putExtra("key_split_mode", TPlO3.VIA_EXISTING_GROUP);
                intent.putExtra("key_source", source);
                activity.startActivity(intent);
            }
        }

        public final void eLbhX59K(Activity activity, boolean z10, boolean z11, String str, String str2, String str3, Q5YIo source, String externalSource) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(externalSource, "externalSource");
            if (activity != null) {
                Intent intent = new Intent(activity, (Class<?>) APCSplitPaymentActivity.class);
                intent.putExtra("chat_key_split_name", str);
                intent.putExtra("chat_key_split_amount", str3);
                intent.putExtra("chat_key_group_name", str2);
                intent.putExtra("CHAT_IS_PAID_BY_YOU", z10);
                intent.putExtra("CHAT_CAN_SPLIT_NAME", z11);
                intent.putExtra("chat_key_split_external_source", externalSource);
                intent.putExtra("key_split_mode", TPlO3.VIA_SELECTING_MEMBERS);
                intent.putExtra("key_source", source);
                activity.startActivity(intent);
            }
        }

        public final void eszJ2B0a(Activity activity, boolean z10, boolean z11, String str, String str2, Q5YIo source, String str3, String str4) {
            Intrinsics.checkNotNullParameter(source, "source");
            if (activity != null) {
                Intent intent = new Intent(activity, (Class<?>) APCSplitPaymentActivity.class);
                intent.putExtra("key_split_mode", TPlO3.VIA_CHAT_WINDOW_SPLIT_BUTTON);
                if (str == null) {
                    str = "";
                }
                intent.putExtra("chat_key_group_name", str);
                intent.putExtra("CHAT_IS_PAID_BY_YOU", z10);
                intent.putExtra("CHAT_CAN_SPLIT_NAME", z11);
                intent.putExtra("chat_key_split_amount", str3);
                intent.putExtra("key_source", source);
                intent.putExtra("chat_key_group_channel_url", str2);
                intent.putExtra("chat_key_split_name", str4);
                activity.startActivity(intent);
            }
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements p186g2.SFMiYa {
        public N1vNRFSd() {
        }

        @Override // p186g2.SFMiYa
        public void aXYSYCVY(double d10, B2.XbU7b splitModel) {
            Intrinsics.checkNotNullParameter(splitModel, "splitModel");
            APCSplitPaymentActivity.this.xINpNt2d().nuVNgEgU(APCSplitPaymentActivity.this.nQhc4EwB().qLLw0g().isChecked(), d10, splitModel);
        }

        @Override // p186g2.SFMiYa
        public void eszJ2B0a(String uniqueId, double d10, double d11) {
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            APCSplitPaymentActivity.this.xINpNt2d().kHUok5hr(uniqueId, d10, d11);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 extends FunctionReferenceImpl implements Function1 {
        public static final RFQ3AA8 INSTANCE = new RFQ3AA8();

        public RFQ3AA8() {
            super(1, M2.W7Cnq5.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/paytm/android/chat/databinding/ChatActivitySplitPaymentBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final M2.W7Cnq5 invoke(LayoutInflater p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return M2.W7Cnq5.eLbhX59K(p10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        int label;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return APCSplitPaymentActivity.this.new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            APCSplitPaymentActivity aPCSplitPaymentActivity = APCSplitPaymentActivity.this;
            aPCSplitPaymentActivity.groupCoverImages = aPCSplitPaymentActivity.njNibPNp().pv6OM();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Unit a3NdtE(final APCSplitPaymentActivity aPCSplitPaymentActivity, final Button button) {
        aPCSplitPaymentActivity.gYrer6().postDelayed(new Runnable() { // from class: com.paytm.android.chat.activity.groups.YcaGN
            @Override // java.lang.Runnable
            public final void run() {
                APCSplitPaymentActivity.ngYtJ1cC(this.njNibPNp, button);
            }
        }, 1000L);
        return Unit.INSTANCE;
    }

    public static final Unit bHQIPFRl(APCSplitPaymentActivity aPCSplitPaymentActivity, boolean z10) {
        aPCSplitPaymentActivity.xINpNt2d().jcL6PiUV();
        return Unit.INSTANCE;
    }

    private final void h8vFiYqL() {
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        String stringExtra4;
        String stringExtra5;
        VPCSplitPaymentVM vPCSplitPaymentVMXINpNt2d = xINpNt2d();
        Intent intent = getIntent();
        String str = "";
        if (intent == null || (stringExtra = intent.getStringExtra("chat_key_group_name")) == null) {
            stringExtra = "";
        }
        vPCSplitPaymentVMXINpNt2d.ytuWpJ(stringExtra);
        VPCSplitPaymentVM vPCSplitPaymentVMXINpNt2d2 = xINpNt2d();
        Intent intent2 = getIntent();
        if (intent2 == null || (stringExtra2 = intent2.getStringExtra("chat_key_split_name")) == null) {
            stringExtra2 = "";
        }
        vPCSplitPaymentVMXINpNt2d2.rFPiQv6(stringExtra2);
        VPCSplitPaymentVM vPCSplitPaymentVMXINpNt2d3 = xINpNt2d();
        Intent intent3 = getIntent();
        if (intent3 == null || (stringExtra3 = intent3.getStringExtra("chat_key_group_channel_url")) == null) {
            stringExtra3 = "";
        }
        vPCSplitPaymentVMXINpNt2d3.mbqfW(stringExtra3);
        Intent intent4 = getIntent();
        if (intent4 == null || (stringExtra4 = intent4.getStringExtra("chat_key_split_amount")) == null) {
            stringExtra4 = "";
        }
        VPCSplitPaymentVM vPCSplitPaymentVMXINpNt2d4 = xINpNt2d();
        Double doubleOrNull = StringsKt.toDoubleOrNull(stringExtra4);
        vPCSplitPaymentVMXINpNt2d4.lfkSI(doubleOrNull != null ? doubleOrNull.doubleValue() : 0.0d);
        if (xINpNt2d().getMode() == TPlO3.VIA_SELECTING_MEMBERS) {
            xINpNt2d().ygu2r(p279j3.MY3jR.eszJ2B0a.aXYSYCVY(this.groupCoverImages));
        }
        VPCSplitPaymentVM vPCSplitPaymentVMXINpNt2d5 = xINpNt2d();
        Intent intent5 = getIntent();
        if (intent5 != null && (stringExtra5 = intent5.getStringExtra("chat_key_split_external_source")) != null) {
            str = stringExtra5;
        }
        vPCSplitPaymentVMXINpNt2d5.aJzbOa5L(str);
    }

    public static final Unit jm5yZfKh(APCSplitPaymentActivity aPCSplitPaymentActivity) {
        aPCSplitPaymentActivity.dJso1().rjljd6i("split-screen", R2.W7Cnq5.AUTO_SPLIT_INFO_ICON_CLICK, new String[0]);
        return Unit.INSTANCE;
    }

    public static final Unit jpIDt(APCSplitPaymentActivity aPCSplitPaymentActivity) {
        aPCSplitPaymentActivity.dJso1().rjljd6i("split-EA-screen", R2.W7Cnq5.SEARCH_ICON_CLICK, new String[0]);
        return Unit.INSTANCE;
    }

    public static final boolean kZTVc(APCSplitPaymentActivity aPCSplitPaymentActivity, MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    public static final Unit mOqPmzTu(APCSplitPaymentActivity aPCSplitPaymentActivity, Toolbar it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        aPCSplitPaymentActivity.setSupportActionBar(it2);
        return Unit.INSTANCE;
    }

    public static final p186g2.Jg4Z0Io9 ncaY0ovd() {
        return new p186g2.Jg4Z0Io9();
    }

    public static final void ngYtJ1cC(APCSplitPaymentActivity aPCSplitPaymentActivity, Button button) {
        if (aPCSplitPaymentActivity.xINpNt2d().getCanContinue()) {
            p403n3.MY3jR.eszJ2B0a(button);
            Double dUTIfLNK0 = aPCSplitPaymentActivity.pShAnnp().eszJ2B0a().uTIfLNK0();
            String strValueOf = String.valueOf(aPCSplitPaymentActivity.pShAnnp().eLbhX59K().getText());
            aPCSplitPaymentActivity.xINpNt2d().lfkSI(dUTIfLNK0 != null ? dUTIfLNK0.doubleValue() : 0.0d);
            aPCSplitPaymentActivity.xINpNt2d().rFPiQv6(strValueOf);
            if (!aPCSplitPaymentActivity.nQhc4EwB().qLLw0g().isChecked() && (aPCSplitPaymentActivity.nQhc4EwB().qLLw0g().isChecked() || aPCSplitPaymentActivity.xINpNt2d().getRemainingAmount() != 0.0d)) {
                String string = aPCSplitPaymentActivity.getString(com.paytm.android.chat.LksRT6.chat_split_calculation_error, com.paytm.android.chat.utils.GU39Hcg.eszJ2B0a.aXYSYCVY(String.valueOf(aPCSplitPaymentActivity.xINpNt2d().getTotalAmount())));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                aPCSplitPaymentActivity.zQo6G(string, com.paytm.android.chat.utils.UjGBKKw.ERROR);
                return;
            }
            if (!aPCSplitPaymentActivity.xINpNt2d().eGN7m5() || aPCSplitPaymentActivity.xINpNt2d().getIsMemberSelectionShown()) {
                String string2 = button.getContext().getString(com.paytm.android.chat.LksRT6.chat_split_creation_in_progress);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                yhZm6(aPCSplitPaymentActivity, string2, null, 2, null);
                aPCSplitPaymentActivity.rnrPz2FW(aPCSplitPaymentActivity.xINpNt2d().getMChannel() != null);
                if (aPCSplitPaymentActivity.xINpNt2d().getMode() == TPlO3.VIA_SELECTING_MEMBERS && aPCSplitPaymentActivity.xINpNt2d().getMChannel() == null) {
                    aPCSplitPaymentActivity.xINpNt2d().zY0gbzI();
                    return;
                } else {
                    aPCSplitPaymentActivity.xINpNt2d().fxjjp3L();
                    return;
                }
            }
            if (dUTIfLNK0 == null || Intrinsics.areEqual(dUTIfLNK0, 0.0d)) {
                RoboTextView roboTextViewIvfTYNl = aPCSplitPaymentActivity.pShAnnp().ivfTYNl();
                int i10 = com.paytm.android.chat.NUIvmoc.chat_fd5154;
                roboTextViewIvfTYNl.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(aPCSplitPaymentActivity, i10));
                aPCSplitPaymentActivity.pShAnnp().eszJ2B0a().setError(i10);
                aPCSplitPaymentActivity.pShAnnp().eszJ2B0a().getEtAmount().requestFocus();
                aPCSplitPaymentActivity.uvpAZ();
                aPCSplitPaymentActivity.v8p4FNN("Amount not filled");
                return;
            }
            aPCSplitPaymentActivity.dJso1().rjljd6i("split-EA-screen", R2.W7Cnq5.EAS_CONTINUE_CLICK, aPCSplitPaymentActivity.xINpNt2d().getSource().getTitle(), "true", String.valueOf(com.paytm.android.chat.utils.ItX6BnZf.aXYSYCVY(dUTIfLNK0.doubleValue(), 0, null, 2, null).length()));
            aPCSplitPaymentActivity.pShAnnp().eLbhX59K().setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            aPCSplitPaymentActivity.zECWbFJ(true);
            aPCSplitPaymentActivity.oBgel(false);
            aPCSplitPaymentActivity.nQhc4EwB().gA0EO(false);
            aPCSplitPaymentActivity.xINpNt2d().ytuWpJ(aPCSplitPaymentActivity.xINpNt2d().getGroupName());
            aPCSplitPaymentActivity.xINpNt2d().ywA25jds(TPlO3.VIA_EXISTING_GROUP);
            aPCSplitPaymentActivity.xINpNt2d().nTsRtF9();
            aPCSplitPaymentActivity.xINpNt2d().xh7Miikf();
            aPCSplitPaymentActivity.mEx3H(false);
            TextInputEditText textInputEditTextELbhX59K = aPCSplitPaymentActivity.pShAnnp().eLbhX59K();
            Editable text = aPCSplitPaymentActivity.pShAnnp().eLbhX59K().getText();
            textInputEditTextELbhX59K.setVisibility(!(text == null || StringsKt.isBlank(text)) ? 0 : 8);
            aPCSplitPaymentActivity.nQhc4EwB().eImdmIyv().setVisibility(0);
            aPCSplitPaymentActivity.nQhc4EwB().rJCQt16().setVisibility(0);
            aPCSplitPaymentActivity.nQhc4EwB().eImdmIyv().setText(aPCSplitPaymentActivity.getString(com.paytm.android.chat.LksRT6.chat_total_number_of_members, Integer.valueOf(aPCSplitPaymentActivity.xINpNt2d().getGroupMemberList().size())));
            aPCSplitPaymentActivity.nQhc4EwB().rJCQt16().setText(aPCSplitPaymentActivity.getString(com.paytm.android.chat.LksRT6.chat_splitting_equally_among_all_members));
            aPCSplitPaymentActivity.xINpNt2d().j7Fl83(true);
        }
    }

    private final void oXeC8() {
        dxmdhl6((ConstraintLayout) findViewById(com.paytm.android.chat.JmXmcSi.parentLayout));
        AppBarLayout appBarLayout = (AppBarLayout) findViewById(com.paytm.android.chat.JmXmcSi.appBarLayout);
        View viewInflate = LayoutInflater.from(appBarLayout.getContext()).inflate(com.paytm.android.chat.Jg4Z0Io9.chat_split_header_sticky_layout, (ViewGroup) appBarLayout, false);
        appBarLayout.addView(viewInflate);
        FrameLayout frameLayout = (FrameLayout) findViewById(com.paytm.android.chat.JmXmcSi.flSplit);
        fNlKEW8((Button) findViewById(com.paytm.android.chat.JmXmcSi.btnContinueFloater));
        frameLayout.removeAllViews();
        LayoutInflater.from(frameLayout.getContext()).inflate(com.paytm.android.chat.Jg4Z0Io9.chat_split_page, (ViewGroup) frameLayout, true);
        k1LND7E1(new p125e2.W7Cnq5(lCjgB6Qn()));
        Intrinsics.checkNotNull(viewInflate);
        Intrinsics.checkNotNull(frameLayout);
        catQJwg(new p125e2.XbU7b(viewInflate, frameLayout, lCjgB6Qn(), new Function0() { // from class: com.paytm.android.chat.activity.groups.Kuh1mAB7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return APCSplitPaymentActivity.jpIDt(this.njNibPNp);
            }
        }, new Function0() { // from class: com.paytm.android.chat.activity.groups.ECK8f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return APCSplitPaymentActivity.jm5yZfKh(this.njNibPNp);
            }
        }, new Function0() { // from class: com.paytm.android.chat.activity.groups.ZTkvew3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return APCSplitPaymentActivity.qg4zObi(this.njNibPNp);
            }
        }));
        oXxpXY(new p125e2.GU39Hcg(nQhc4EwB()));
        p125e2.XbU7b xbU7bNQhc4EwB = nQhc4EwB();
        Object systemService = getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        xbU7bNQhc4EwB.wtGiK9b((WindowManager) systemService);
        nQhc4EwB().dUI84(new Function1() { // from class: com.paytm.android.chat.activity.groups.ZQB7k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return APCSplitPaymentActivity.rezJjFJo(this.njNibPNp, (String) obj);
            }
        });
        nQhc4EwB().fk0tr(new Function1() { // from class: com.paytm.android.chat.activity.groups.AL02fFI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return APCSplitPaymentActivity.bHQIPFRl(this.njNibPNp, ((Boolean) obj).booleanValue());
            }
        });
        nQhc4EwB().sMxPLer().setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.chat.activity.groups.VX4rr
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                APCSplitPaymentActivity.ymaVJO(this.njNibPNp, view);
            }
        });
        z8FYmQ();
        qH1ZRC();
    }

    private final void qH1ZRC() {
        final Button buttonGYrer6 = gYrer6();
        buttonGYrer6.setText(xINpNt2d().getChannelUrl().length() == 0 ? getString(com.paytm.android.chat.LksRT6.chat_create) : getString(com.paytm.android.chat.LksRT6.chat_continue));
        Q2.RFQ3AA8.MY3jR.aXYSYCVY(xcLzV(), gYrer6(), buttonGYrer6.getText().toString(), true, null, 8, null);
        com.paytm.android.chat.Bv3FS.eLbhX59K(buttonGYrer6, SFConstants.SF_INFO_BAR_SWITCHING_DELAY, new Function0() { // from class: com.paytm.android.chat.activity.groups.QLaNltKD
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return APCSplitPaymentActivity.a3NdtE(this.njNibPNp, buttonGYrer6);
            }
        });
    }

    public static final Unit qg4zObi(APCSplitPaymentActivity aPCSplitPaymentActivity) {
        aPCSplitPaymentActivity.dJso1().rjljd6i("split-EA-screen", R2.W7Cnq5.EAS_SEARCH_BAR_CLICK, "true");
        return Unit.INSTANCE;
    }

    public static final Unit rezJjFJo(APCSplitPaymentActivity aPCSplitPaymentActivity, String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        aPCSplitPaymentActivity.xINpNt2d().mnnFu(query);
        return Unit.INSTANCE;
    }

    public static final Unit tGEOvI2(APCSplitPaymentActivity aPCSplitPaymentActivity, boolean z10) {
        if (z10) {
            aPCSplitPaymentActivity.xINpNt2d().jcL6PiUV();
        } else {
            aPCSplitPaymentActivity.xINpNt2d().lAA5v0F();
        }
        return Unit.INSTANCE;
    }

    private final void v8p4FNN(String cause) {
        String strAXYSYCVY;
        R2.N1vNRFSd n1vNRFSdDJso1 = dJso1();
        R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.EAS_CONTINUE_CLICK_FAILED;
        String title = xINpNt2d().getSource().getTitle();
        Double dUTIfLNK0 = pShAnnp().eszJ2B0a().uTIfLNK0();
        String string = ((dUTIfLNK0 == null || (strAXYSYCVY = com.paytm.android.chat.utils.ItX6BnZf.aXYSYCVY(dUTIfLNK0.doubleValue(), 0, null, 2, null)) == null) ? "0" : Integer.valueOf(strAXYSYCVY.length())).toString();
        if (cause == null) {
            cause = QrScanSessionLogger.ACTION_OTHERS;
        }
        n1vNRFSdDJso1.rjljd6i("split-EA-screen", w7Cnq5, title, "true", string, cause);
    }

    public static final void wPmIc(APCSplitPaymentActivity aPCSplitPaymentActivity, CompoundButton compoundButton, boolean z10) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        if (z10) {
            aPCSplitPaymentActivity.xINpNt2d().jcL6PiUV();
        } else {
            aPCSplitPaymentActivity.xINpNt2d().lAA5v0F();
        }
    }

    private final void yfybksym() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), p310k3.MY3jR.aXYSYCVY(), null, new XbU7b(null), 2, null);
    }

    public static /* synthetic */ void yhZm6(APCSplitPaymentActivity aPCSplitPaymentActivity, String str, com.paytm.android.chat.utils.UjGBKKw ujGBKKw, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            ujGBKKw = com.paytm.android.chat.utils.UjGBKKw.INFO;
        }
        aPCSplitPaymentActivity.zQo6G(str, ujGBKKw);
    }

    public static final void ymaVJO(APCSplitPaymentActivity aPCSplitPaymentActivity, View view) {
        if (Intrinsics.areEqual(aPCSplitPaymentActivity.nQhc4EwB().sMxPLer().getText(), aPCSplitPaymentActivity.getString(com.paytm.android.chat.LksRT6.chat_select_all))) {
            aPCSplitPaymentActivity.xINpNt2d().uGNMI();
        } else {
            aPCSplitPaymentActivity.xINpNt2d().eeGvX4e();
        }
    }

    private final void z8FYmQ() {
        String strAaT6EaG;
        if (xINpNt2d().getGroupName().length() == 0) {
            strAaT6EaG = getString(com.paytm.android.chat.LksRT6.chat_with_a_group_of_friends);
        } else {
            strAaT6EaG = xINpNt2d().getGroupName();
            if (xINpNt2d().getMode() == TPlO3.VIA_SELECTING_MEMBERS) {
                xINpNt2d().ytuWpJ("");
            } else {
                strAaT6EaG = getString(com.paytm.android.chat.LksRT6.chat_with_variable_name, xINpNt2d().getGroupName());
                Intrinsics.checkNotNull(strAaT6EaG);
            }
        }
        Intrinsics.checkNotNull(strAaT6EaG);
        pShAnnp().rjljd6i(getSupportActionBar(), new Function1() { // from class: com.paytm.android.chat.activity.groups.O0DWnU
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return APCSplitPaymentActivity.mOqPmzTu(this.njNibPNp, (Toolbar) obj);
            }
        });
        Q2.RFQ3AA8 rfq3aa8XcLzV = xcLzV();
        Toolbar toolbarZDWsfFRp = pShAnnp().zDWsfFRp();
        int i10 = com.paytm.android.chat.LksRT6.chat_split_payment;
        Q2.RFQ3AA8.MY3jR.aXYSYCVY(rfq3aa8XcLzV, toolbarZDWsfFRp, getString(i10) + strAaT6EaG, false, null, 8, null);
        p125e2.W7Cnq5 w7Cnq5PShAnnp = pShAnnp();
        String string = getString(i10);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        w7Cnq5PShAnnp.dUI84(string, strAaT6EaG);
        boolean zEGN7m5 = xINpNt2d().eGN7m5();
        Intent intent = getIntent();
        boolean booleanExtra = intent != null ? intent.getBooleanExtra("CHAT_IS_PAID_BY_YOU", false) : false;
        Intent intent2 = getIntent();
        pShAnnp().osx7Pl0E(zEGN7m5, booleanExtra, intent2 != null ? intent2.getBooleanExtra("CHAT_CAN_SPLIT_NAME", false) : false, xINpNt2d().getTotalAmount(), xINpNt2d().getSplitName());
        p403n3.AAnYcst.eLbhX59K(this, new LNd998w());
        if (xINpNt2d().eGN7m5()) {
            return;
        }
        TextInputEditText textInputEditTextELbhX59K = pShAnnp().eLbhX59K();
        Editable text = pShAnnp().eLbhX59K().getText();
        textInputEditTextELbhX59K.setVisibility(text == null || StringsKt.isBlank(text) ? 8 : 0);
    }

    private final void zQo6G(String message, com.paytm.android.chat.utils.UjGBKKw variant) {
        Snackbar snackbar = this.snackbar;
        if (snackbar != null) {
            snackbar.eImdmIyv();
        }
        Snackbar snackbarAXYSYCVY = com.paytm.android.chat.utils.I1KGSb0S.aXYSYCVY(lCjgB6Qn(), this, message, variant, false, 0, 32, null);
        this.snackbar = snackbarAXYSYCVY;
        if (snackbarAXYSYCVY != null) {
            snackbarAXYSYCVY.kOOHmYh();
        }
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity
    /* JADX INFO: renamed from: aYNvW, reason: merged with bridge method [inline-methods] */
    public VPCSplitPaymentVM xINpNt2d() {
        return (VPCSplitPaymentVM) this.viewModel.getValue();
    }

    public final p186g2.Jg4Z0Io9 cVesuPTl() {
        return (p186g2.Jg4Z0Io9) this.splitAdapter.getValue();
    }

    public final void catQJwg(p125e2.XbU7b xbU7b) {
        Intrinsics.checkNotNullParameter(xbU7b, "<set-?>");
        this.bottomScrollView = xbU7b;
    }

    public final void d2pAT() {
        gYrer6().setEnabled(false);
        pLwVUFgf();
    }

    public final R2.N1vNRFSd dJso1() {
        R2.N1vNRFSd n1vNRFSd = this.analyticsManager;
        if (n1vNRFSd != null) {
            return n1vNRFSd;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsManager");
        return null;
    }

    @Override // com.paytm.android.chat.base.APCBaseActivity
    public void dUMDR3() {
        boolean zEGN7m5 = xINpNt2d().eGN7m5();
        oXeC8();
        oBgel(zEGN7m5);
        zECWbFJ(!zEGN7m5);
        hbAvDA5();
        jac3rpKK(fc6oya3h.RFQ3AA8.eLbhX59K(this, com.paytm.android.chat.NUIvmoc.color_F5F9FE), true);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(final MotionEvent ev) {
        ViewParent parent;
        Intrinsics.checkNotNullParameter(ev, "ev");
        Boolean bool = (Boolean) AppUtilKt.wZvYQ(null, new Function0() { // from class: com.paytm.android.chat.activity.groups.BgOcqi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(APCSplitPaymentActivity.kZTVc(this.njNibPNp, ev));
            }
        }, 1, null);
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        int x10 = (int) ev.getX();
        int y10 = (int) ev.getY();
        View currentFocus = getCurrentFocus();
        Object parent2 = (currentFocus == null || (parent = currentFocus.getParent()) == null) ? null : parent.getParent();
        View view = parent2 instanceof View ? (View) parent2 : null;
        if (view == null || !AppUtilKt.c1pvtY(view).contains(x10, y10)) {
            View currentFocus2 = getCurrentFocus();
            EditText editText = currentFocus2 instanceof EditText ? (EditText) currentFocus2 : null;
            if (editText != null && ev.getAction() == 1 && !AppUtilKt.c1pvtY(editText).contains(x10, y10)) {
                Object systemService = getSystemService("input_method");
                InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                if (inputMethodManager != null) {
                    View currentFocus3 = getWindow().getCurrentFocus();
                    inputMethodManager.hideSoftInputFromWindow(currentFocus3 != null ? currentFocus3.getWindowToken() : null, 0);
                }
                View currentFocus4 = getWindow().getCurrentFocus();
                if (currentFocus4 != null) {
                    currentFocus4.clearFocus();
                }
            }
        }
        return zBooleanValue;
    }

    public final void dxmdhl6(ConstraintLayout constraintLayout) {
        Intrinsics.checkNotNullParameter(constraintLayout, "<set-?>");
        this.parentLayout = constraintLayout;
    }

    public final void ekiPo() {
        TPlO3 tPlO3M8rcW6 = xINpNt2d().getMode();
        Q5YIo q5YIoRJZoEBN = xINpNt2d().getSource();
        if (tPlO3M8rcW6 == TPlO3.VIA_CHAT_WINDOW_SPLIT_BUTTON) {
            dJso1().rjljd6i("split-EA-screen", R2.W7Cnq5.SPLIT_EA_SCREEN_LOAD, q5YIoRJZoEBN.getTitle(), String.valueOf(jbJcSKo(getIntent())));
        }
    }

    public final void fNlKEW8(Button button) {
        Intrinsics.checkNotNullParameter(button, "<set-?>");
        this.btnContinueFloater = button;
    }

    public final p125e2.GU39Hcg fl0uGCpi() {
        p125e2.GU39Hcg gU39Hcg = this.selectionMembersView;
        if (gU39Hcg != null) {
            return gU39Hcg;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectionMembersView");
        return null;
    }

    public final Button gYrer6() {
        Button button = this.btnContinueFloater;
        if (button != null) {
            return button;
        }
        Intrinsics.throwUninitializedPropertyAccessException("btnContinueFloater");
        return null;
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity
    public com.paytm.android.chat.managers.syncing.MY3jR gmzPK() {
        com.paytm.android.chat.managers.syncing.MY3jR mY3jR = this.syncManager;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("syncManager");
        return null;
    }

    public final void hbAvDA5() {
        p125e2.XbU7b xbU7bNQhc4EwB = nQhc4EwB();
        xbU7bNQhc4EwB.mTWLV().setAdapter(cVesuPTl());
        xbU7bNQhc4EwB.mTWLV().setItemAnimator(null);
        xbU7bNQhc4EwB.rtsRj().setText(getString(com.paytm.android.chat.LksRT6.chat_this_member_does_not_exist_in_the_group));
        cVesuPTl().qLLw0g(new N1vNRFSd());
    }

    public final p126e3.LNd998w idA9qq() {
        p126e3.LNd998w lNd998w = this.utilityUseCase;
        if (lNd998w != null) {
            return lNd998w;
        }
        Intrinsics.throwUninitializedPropertyAccessException("utilityUseCase");
        return null;
    }

    public final void jMJwZ() {
        gYrer6().setEnabled(true);
        com.paytm.android.chat.Bv3FS.nyeBEo(gYrer6());
        qfNLGfG();
    }

    public final int jbJcSKo(Intent intent) {
        if (intent == null) {
            return 0;
        }
        String stringExtra = intent.getStringExtra("chat_key_split_name");
        boolean z10 = stringExtra == null || StringsKt.isBlank(stringExtra);
        String stringExtra2 = intent.getStringExtra("chat_key_split_amount");
        boolean z11 = stringExtra2 == null || StringsKt.isBlank(stringExtra2);
        if (!z10 && !z11) {
            return 3;
        }
        if (z11) {
            return !z10 ? 2 : 0;
        }
        return 1;
    }

    public final void k1LND7E1(p125e2.W7Cnq5 w7Cnq5) {
        Intrinsics.checkNotNullParameter(w7Cnq5, "<set-?>");
        this.collapsingToolbar = w7Cnq5;
    }

    public final void kizXFy(double updatedRemainingAmount) {
        String strAXYSYCVY = com.paytm.android.chat.utils.GU39Hcg.eszJ2B0a.aXYSYCVY(String.valueOf(Math.abs(updatedRemainingAmount)));
        nQhc4EwB().n84TFkA9().setText("₹" + strAXYSYCVY);
        if (updatedRemainingAmount < 0.0d) {
            nQhc4EwB().bsO5Vo().setText(getString(com.paytm.android.chat.LksRT6.chat_amount_exceeded_by));
            nQhc4EwB().n84TFkA9().setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, com.paytm.android.chat.NUIvmoc.color_FD5154));
        } else {
            nQhc4EwB().bsO5Vo().setText(getString(com.paytm.android.chat.LksRT6.chat_remaining_amount));
            nQhc4EwB().n84TFkA9().setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, com.paytm.android.chat.NUIvmoc.chat_color_101010));
        }
        xINpNt2d().xtQACAHT(!(updatedRemainingAmount == 0.0d));
    }

    public final ConstraintLayout lCjgB6Qn() {
        ConstraintLayout constraintLayout = this.parentLayout;
        if (constraintLayout != null) {
            return constraintLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
        return null;
    }

    public final void lF33E() {
        nQhc4EwB().qLLw0g().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.paytm.android.chat.activity.groups.FsJiNjAN
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                APCSplitPaymentActivity.wPmIc(this.njNibPNp, compoundButton, z10);
            }
        });
    }

    @Override // com.paytm.android.chat.base.Lx1jI
    /* JADX INFO: renamed from: loUCr, reason: merged with bridge method [inline-methods] */
    public ANdw3bYe ixFdeR() {
        Intent intent = getIntent();
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra("key_split_mode") : null;
        TPlO3 tPlO3 = serializableExtra instanceof TPlO3 ? (TPlO3) serializableExtra : null;
        if (tPlO3 == null) {
            throw new IllegalArgumentException("No Matching KEY_SPLIT_MODE Found");
        }
        Intent intent2 = getIntent();
        Serializable serializableExtra2 = intent2 != null ? intent2.getSerializableExtra("key_source") : null;
        Q5YIo q5YIo = serializableExtra2 instanceof Q5YIo ? (Q5YIo) serializableExtra2 : null;
        if (q5YIo != null) {
            return new ANdw3bYe("", tPlO3, q5YIo, null, null, null, null, 120, null);
        }
        throw new IllegalArgumentException("No Matching KEY_SPLIT_SOURCE Found");
    }

    public final void mEx3H(boolean isFocusable) {
        pShAnnp().oZ7qYn(isFocusable);
    }

    public final p125e2.XbU7b nQhc4EwB() {
        p125e2.XbU7b xbU7b = this.bottomScrollView;
        if (xbU7b != null) {
            return xbU7b;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bottomScrollView");
        return null;
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity
    public void nhkrxQ() {
        super.nhkrxQ();
        xINpNt2d().lLajV96G();
    }

    public final void oBgel(boolean isVisible) {
        nQhc4EwB().egsKh(isVisible);
    }

    public final void oXxpXY(p125e2.GU39Hcg gU39Hcg) {
        Intrinsics.checkNotNullParameter(gU39Hcg, "<set-?>");
        this.selectionMembersView = gU39Hcg;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!xINpNt2d().eGN7m5() || !xINpNt2d().getIsMemberSelectionShown()) {
            super.onBackPressed();
            return;
        }
        xINpNt2d().ahxwvx7();
        zECWbFJ(false);
        mEx3H(true);
        oBgel(true);
        p403n3.MY3jR.eszJ2B0a(lCjgB6Qn());
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() != 16908332) {
            return false;
        }
        onBackPressed();
        return true;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        fl0uGCpi().eLbhX59K(this);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        fl0uGCpi().eLbhX59K(null);
    }

    public final p125e2.W7Cnq5 pShAnnp() {
        p125e2.W7Cnq5 w7Cnq5 = this.collapsingToolbar;
        if (w7Cnq5 != null) {
            return w7Cnq5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("collapsingToolbar");
        return null;
    }

    public final void pWVfDNv(int editedMemberCount) {
        String string;
        if (editedMemberCount != 0) {
            string = editedMemberCount != 1 ? getString(com.paytm.android.chat.LksRT6.chat_total_number_of_edited_members, Integer.valueOf(editedMemberCount)) : getString(com.paytm.android.chat.LksRT6.chat_total_number_of_edited_member, Integer.valueOf(editedMemberCount));
        } else {
            string = nQhc4EwB().qLLw0g().isChecked() ? getString(com.paytm.android.chat.LksRT6.chat_splitting_equally_among_all_members) : "";
        }
        Intrinsics.checkNotNull(string);
        nQhc4EwB().rJCQt16().setText(string);
    }

    public final com.paytm.android.chat.GU39Hcg pnM8H() {
        com.paytm.android.chat.GU39Hcg gU39Hcg = this.genericChatInteractionHelper;
        if (gU39Hcg != null) {
            return gU39Hcg;
        }
        Intrinsics.throwUninitializedPropertyAccessException("genericChatInteractionHelper");
        return null;
    }

    @Override // g2.Bv3FS.AAnYcst
    public void rCZ0V(p217h2.TPlO3 user) {
        Intrinsics.checkNotNullParameter(user, "user");
        xINpNt2d().o8XBpFs(user);
        nQhc4EwB().q1ORKN().getText().clear();
    }

    public final void rnrPz2FW(boolean isGroupExist) {
        dJso1().rjljd6i("split-screen", R2.W7Cnq5.CREATE_SPLIT_CLICKED, (xINpNt2d().getSource() == Q5YIo.DEEPLINK || xINpNt2d().getSource() == Q5YIo.MONEY_TRANSFER_POST_SUCCESS) ? xINpNt2d().getExternalSource() : xINpNt2d().getSource().getTitle(), String.valueOf(xINpNt2d().getGroupMemberList().size()), String.valueOf(nQhc4EwB().qLLw0g().isChecked()), String.valueOf(isGroupExist), String.valueOf(xINpNt2d().getSplitName().length() > 0));
    }

    @Override // com.paytm.android.chat.base.APCBaseActivity
    /* JADX INFO: renamed from: sKXAQ1t, reason: merged with bridge method [inline-methods] */
    public M2.W7Cnq5 xDFeab8G() {
        return (M2.W7Cnq5) this.binding.getValue();
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity
    public void sRtu3PUY() {
        N2.MY3jR.eszJ2B0a().z3luKc(this);
        yfybksym();
        h8vFiYqL();
        ekiPo();
    }

    @Override // com.paytm.android.chat.base.APCBaseActivity
    /* JADX INFO: renamed from: ut8kMkOs, reason: merged with bridge method [inline-methods] */
    public void utI2b6(Y2.ItX6BnZf state) {
        String strAXYSYCVY;
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof Y2.ItX6BnZf.LNd998w) {
            Y2.ItX6BnZf.LNd998w lNd998w = (Y2.ItX6BnZf.LNd998w) state;
            if (lNd998w.eszJ2B0a().isEmpty()) {
                return;
            }
            nQhc4EwB().eImdmIyv().setText(getString(com.paytm.android.chat.LksRT6.chat_total_number_of_members, Integer.valueOf(lNd998w.eszJ2B0a().size())));
            xINpNt2d().xh7Miikf();
            return;
        }
        if (state instanceof Y2.ItX6BnZf.N1vNRFSd) {
            p125e2.GU39Hcg gU39HcgFl0uGCpi = fl0uGCpi();
            Y2.ItX6BnZf.N1vNRFSd n1vNRFSd = (Y2.ItX6BnZf.N1vNRFSd) state;
            List listAXYSYCVY = n1vNRFSd.aXYSYCVY();
            String string = getString(com.paytm.android.chat.LksRT6.chat_total_number_of_members, Integer.valueOf(n1vNRFSd.eLbhX59K()));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = getString(com.paytm.android.chat.LksRT6.chat_out_of_selected_members, Integer.valueOf(n1vNRFSd.eszJ2B0a()), Integer.valueOf(n1vNRFSd.eLbhX59K()));
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String string3 = getString(n1vNRFSd.zDWsfFRp() ? com.paytm.android.chat.LksRT6.chat_deselect_all : com.paytm.android.chat.LksRT6.chat_select_all);
            Intrinsics.checkNotNull(string3);
            gU39HcgFl0uGCpi.aXYSYCVY(listAXYSYCVY, string, string2, string3);
            return;
        }
        if (state instanceof Y2.ItX6BnZf.Bv3FS) {
            Y2.ItX6BnZf.Bv3FS bv3FS = (Y2.ItX6BnZf.Bv3FS) state;
            x1WJE9FH(bv3FS.eszJ2B0a().eszJ2B0a() > 0);
            pWVfDNv(bv3FS.eszJ2B0a().eszJ2B0a());
            kizXFy(bv3FS.eszJ2B0a().aXYSYCVY());
            if (bv3FS.eszJ2B0a().zDWsfFRp()) {
                nQhc4EwB().qLLw0g().setOnCheckedChangeListener(null);
                nQhc4EwB().qLLw0g().setChecked(!bv3FS.eszJ2B0a().zDWsfFRp());
                lF33E();
            }
            cVesuPTl().submitList(bv3FS.eszJ2B0a().eLbhX59K());
            return;
        }
        if (state instanceof Y2.ItX6BnZf.GU39Hcg) {
            kizXFy(((Y2.ItX6BnZf.GU39Hcg) state).eszJ2B0a());
            return;
        }
        if (state instanceof Y2.ItX6BnZf.Lx1jI) {
            jMJwZ();
            Y2.ItX6BnZf.Lx1jI lx1jI = (Y2.ItX6BnZf.Lx1jI) state;
            if (lx1jI.eLbhX59K()) {
                strAXYSYCVY = getString(com.paytm.android.chat.LksRT6.chat_split_calculation_error, String.valueOf(xINpNt2d().getTotalAmount()));
            } else {
                strAXYSYCVY = lx1jI.aXYSYCVY();
                if (strAXYSYCVY == null) {
                    strAXYSYCVY = getString(com.paytm.android.chat.LksRT6.some_went_wrong);
                    Intrinsics.checkNotNullExpressionValue(strAXYSYCVY, "getString(...)");
                }
            }
            Intrinsics.checkNotNull(strAXYSYCVY);
            R2.N1vNRFSd n1vNRFSdDJso1 = dJso1();
            R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.CREATE_SPLIT_CLICKED_FAILED;
            String title = xINpNt2d().getSource().getTitle();
            String strValueOf = String.valueOf(xINpNt2d().getGroupMemberList().size());
            String strValueOf2 = String.valueOf(nQhc4EwB().qLLw0g().isChecked());
            String strEszJ2B0a = lx1jI.eszJ2B0a();
            if (strEszJ2B0a == null) {
                strEszJ2B0a = QrScanSessionLogger.ACTION_OTHERS;
            }
            n1vNRFSdDJso1.rjljd6i("split-EA-screen", w7Cnq5, title, strValueOf, strValueOf2, strEszJ2B0a);
            zQo6G(strAXYSYCVY, com.paytm.android.chat.utils.UjGBKKw.ERROR);
            return;
        }
        if (Intrinsics.areEqual(state, Y2.ItX6BnZf.RFQ3AA8.eszJ2B0a)) {
            ChatSearchActivity.INSTANCE.eszJ2B0a(this);
            APCContactsSelectionActivity.INSTANCE.eszJ2B0a(this);
            com.paytm.android.chat.GU39Hcg.egsKh(pnM8H(), this, xINpNt2d().getChannelUrl(), null, false, new MPCChatSourceTracker("chatSplitPaymentScreen", CJRCommonNetworkCall.VerticalId.CHAT, null, null, 12, null), "interface", true, 12, null);
            finish();
            return;
        }
        if (state instanceof Y2.ItX6BnZf.MY3jR) {
            Y2.ItX6BnZf.MY3jR mY3jR = (Y2.ItX6BnZf.MY3jR) state;
            v8p4FNN(mY3jR.eszJ2B0a());
            jMJwZ();
            String strAXYSYCVY2 = mY3jR.aXYSYCVY();
            if (strAXYSYCVY2 == null) {
                strAXYSYCVY2 = getString(com.paytm.android.chat.LksRT6.chat_message_something_went_wrong);
                Intrinsics.checkNotNullExpressionValue(strAXYSYCVY2, "getString(...)");
            }
            zQo6G(strAXYSYCVY2, com.paytm.android.chat.utils.UjGBKKw.ERROR);
            return;
        }
        if (Intrinsics.areEqual(state, Y2.ItX6BnZf.AAnYcst.eszJ2B0a)) {
            xINpNt2d().fxjjp3L();
            return;
        }
        if (state instanceof Y2.ItX6BnZf.JQAVH) {
            int i10 = AAnYcst.eszJ2B0a[((Y2.ItX6BnZf.JQAVH) state).eszJ2B0a().ordinal()];
            if (i10 == 1) {
                jMJwZ();
                return;
            } else if (i10 == 2) {
                d2pAT();
                return;
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                qfNLGfG();
                return;
            }
        }
        if (Intrinsics.areEqual(state, Y2.ItX6BnZf.HicDZW.eszJ2B0a)) {
            jMJwZ();
            nimiGA().showSessionTimeOutAlert(this, null, null, new NetworkCustomError(), false, false);
        } else if (state instanceof Y2.ItX6BnZf.XbU7b) {
            fl0uGCpi().eszJ2B0a(((Y2.ItX6BnZf.XbU7b) state).eszJ2B0a(), idA9qq().dUI84());
        } else if (state instanceof Y2.ItX6BnZf.W7Cnq5) {
            ConstraintLayout constraintLayoutLCjgB6Qn = lCjgB6Qn();
            String string4 = getString(com.paytm.android.chat.LksRT6.chat_amount_per_person_validation);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            com.paytm.android.chat.utils.I1KGSb0S.zDWsfFRp(this, constraintLayoutLCjgB6Qn, string4, false, 0, 12, null).kOOHmYh();
        }
    }

    public final void uvpAZ() {
        pShAnnp().aXYSYCVY().setExpanded(true, true);
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity
    public com.paytm.android.chat.contact.GU39Hcg vo5p9AUA() {
        com.paytm.android.chat.contact.GU39Hcg gU39Hcg = this.contactsManager;
        if (gU39Hcg != null) {
            return gU39Hcg;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contactsManager");
        return null;
    }

    public final void x1WJE9FH(boolean isEnabled) {
        nQhc4EwB().zPJpxWz(isEnabled);
    }

    public final Q2.RFQ3AA8 xcLzV() {
        Q2.RFQ3AA8 rfq3aa8 = this.accessibilityManager;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("accessibilityManager");
        return null;
    }

    public final void zECWbFJ(boolean isVisible) {
        nQhc4EwB().eTQUrp(isVisible, new Function1() { // from class: com.paytm.android.chat.activity.groups.CWlPQz9u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return APCSplitPaymentActivity.tGEOvI2(this.njNibPNp, ((Boolean) obj).booleanValue());
            }
        });
        nQhc4EwB().ceTXybVl(isVisible);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements p403n3.AAnYcst.InterfaceC1572AAnYcst {
        public LNd998w() {
        }

        @Override // p403n3.AAnYcst.InterfaceC1572AAnYcst
        public void ewis9() {
            if (APCSplitPaymentActivity.this.pShAnnp().eszJ2B0a().getEtAmount().isFocusable() || APCSplitPaymentActivity.this.pShAnnp().eLbhX59K().isFocused()) {
                return;
            }
            APCSplitPaymentActivity.this.pShAnnp().aXYSYCVY().setExpanded(false, true);
        }

        @Override // p403n3.AAnYcst.InterfaceC1572AAnYcst
        public void znIff() {
        }
    }
}
