package com.paytm.android.chat.activity.groups;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.D4KLUvX;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.snackbar.Snackbar;
import com.paytm.android.chat.base.APCBaseActivity;
import com.paytm.android.chat.contact.ChatFastScrollerLinearLayout;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.viewmodels.VPCContactSelectionVM;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.utility.RoboTextView;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.oauth.utils.Oyh.RMYshdd;
import net.one97.storefront.utils.KeyboardUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 '2\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u00020\u00052\u00020\u0006:\u0002ª\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\bJ\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\bJ\u000f\u0010\u0019\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\bJ\u000f\u0010\u001a\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\bJ\u000f\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\bJ\u000f\u0010\u001c\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\bJ\u000f\u0010\u001d\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001d\u0010\bJ\u000f\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\bJ!\u0010\"\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u00102\b\b\u0002\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\tH\u0014¢\u0006\u0004\b'\u0010\bJ\u000f\u0010(\u001a\u00020\tH\u0014¢\u0006\u0004\b(\u0010\bJ\u000f\u0010)\u001a\u00020\tH\u0014¢\u0006\u0004\b)\u0010\bJ\u0017\u0010+\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u0004H\u0014¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\t2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\tH\u0014¢\u0006\u0004\b1\u0010\bJ\u0017\u00104\u001a\u00020\t2\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\tH\u0014¢\u0006\u0004\b6\u0010\bR\u001b\u0010;\u001a\u00020\u00028TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\"\u0010C\u001a\u00020<8\u0010@\u0010X\u0091.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010J\u001a\u00020D8\u0010@\u0010X\u0091.¢\u0006\u0012\n\u0004\b)\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010R\u001a\u00020K8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u001b\u0010V\u001a\u00020\u00038TX\u0094\u0084\u0002¢\u0006\f\n\u0004\bS\u00108\u001a\u0004\bT\u0010UR\u0016\u0010Y\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010]\u001a\u00020Z8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010a\u001a\u00020^8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010e\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010i\u001a\u00020f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010m\u001a\u00020j8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010o\u001a\u00020j8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bn\u0010lR\u0016\u0010q\u001a\u00020Z8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bp\u0010\\R\u0016\u0010u\u001a\u00020r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010w\u001a\u00020Z8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bv\u0010\\R\u0016\u0010{\u001a\u00020x8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\by\u0010zR\u0016\u0010\u007f\u001a\u00020|8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b}\u0010~R\u001c\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001a\u0010\u0087\u0001\u001a\u00030\u0084\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001a\u0010\u0089\u0001\u001a\u00030\u0084\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0086\u0001R\u001a\u0010\u008b\u0001\u001a\u00030\u0084\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u0086\u0001R\u001a\u0010\u008f\u0001\u001a\u00030\u008c\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001a\u0010\u0091\u0001\u001a\u00030\u0084\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0086\u0001R\u001a\u0010\u0095\u0001\u001a\u00030\u0092\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001a\u0010\u0099\u0001\u001a\u00030\u0096\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001a\u0010\u009d\u0001\u001a\u00030\u009a\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001a\u0010¡\u0001\u001a\u00030\u009e\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u001a\u0010¥\u0001\u001a\u00030¢\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u001c\u0010©\u0001\u001a\u0005\u0018\u00010¦\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001¨\u0006«\u0001"}, d2 = {"Lcom/paytm/android/chat/activity/groups/APCAddMembersActivity;", "Lcom/paytm/android/chat/base/APCBaseActivity;", "LM2/MY3jR;", "Lcom/paytm/android/chat/viewmodels/VPCContactSelectionVM;", "LY2/JQAVH;", "Lg2/Gyx10a$MY3jR;", "Lg2/RFQ3AA8$AAnYcst;", "<init>", "()V", "", "jbJcSKo", "cVesuPTl", "v8p4FNN", "lCjgB6Qn", "clearSearch", "pnM8H", "", "name", "ajI4U", "(Ljava/lang/String;)V", "", "index", "jpIDt", "(I)V", "initClickListeners", "pWVfDNv", "d2pAT", "uvpAZ", "jMJwZ", "ymaVJO", "nQhc4EwB", "message", "Lcom/paytm/android/chat/utils/UjGBKKw;", p497q7.SFMiYa.INSURANCE_VARIENT, "h8vFiYqL", "(Ljava/lang/String;Lcom/paytm/android/chat/utils/UjGBKKw;)V", "", "bHQIPFRl", "()Z", "dUMDR3", "onStart", "sRtu3PUY", "state", "z8FYmQ", "(LY2/JQAVH;)V", "Lcom/paytm/android/chat/contact/XbU7b;", "chatContactItemModel", "gOqrBax", "(Lcom/paytm/android/chat/contact/XbU7b;)V", "onResume", "Lcom/paytm/android/chat/contact/LNd998w;", "model", "rJCQt16", "(Lcom/paytm/android/chat/contact/LNd998w;)V", "onDestroy", "xnFvJEz", "Lkotlin/Lazy;", "dJso1", "()LM2/MY3jR;", "binding", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "cOkM2", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "gmzPK", "()Lcom/paytm/android/chat/managers/syncing/MY3jR;", "setSyncManager$imsdk_release", "(Lcom/paytm/android/chat/managers/syncing/MY3jR;)V", "syncManager", "Lcom/paytm/android/chat/contact/GU39Hcg;", "Lcom/paytm/android/chat/contact/GU39Hcg;", "vo5p9AUA", "()Lcom/paytm/android/chat/contact/GU39Hcg;", "setContactsManager$imsdk_release", "(Lcom/paytm/android/chat/contact/GU39Hcg;)V", "contactsManager", "LR2/N1vNRFSd;", "ytgMq", "LR2/N1vNRFSd;", "xcLzV", "()LR2/N1vNRFSd;", "setAnalyticsManager", "(LR2/N1vNRFSd;)V", "analyticsManager", "lw3QOa", "sKXAQ1t", "()Lcom/paytm/android/chat/viewmodels/VPCContactSelectionVM;", "viewModel", "qLTwSRg", "I", "numberOfOtherMembersAllowed", "Landroidx/constraintlayout/widget/ConstraintLayout;", "kEFka3", "Landroidx/constraintlayout/widget/ConstraintLayout;", "constraint", "Landroidx/appcompat/widget/Toolbar;", "nhkrxQ", "Landroidx/appcompat/widget/Toolbar;", "toolbar", "Lcom/google/android/material/appbar/AppBarLayout;", "gzG2nSGx", "Lcom/google/android/material/appbar/AppBarLayout;", "appBarLayout", "Landroid/widget/Button;", "aunfN", "Landroid/widget/Button;", "btAddMembers", "Landroidx/recyclerview/widget/RecyclerView;", "lxTJQA", "Landroidx/recyclerview/widget/RecyclerView;", "rvContacts", "c7YX1WU9", "rvSelectedContacts", "unpHX", "layoutNoSearchResults", "Landroid/widget/TextView;", "jac3rpKK", "Landroid/widget/TextView;", "tvNoContactsDesc", "egwiL", "clSearch", "Landroid/widget/EditText;", "hPPIn", "Landroid/widget/EditText;", "etSearch", "Landroid/widget/ImageView;", "tEbMphw", "Landroid/widget/ImageView;", "ivClear", "Lcom/google/android/material/snackbar/Snackbar;", "vzUOf", "Lcom/google/android/material/snackbar/Snackbar;", "snackbar", "Lcom/paytm/utility/RoboTextView;", "tsE7SX", "Lcom/paytm/utility/RoboTextView;", "tvRemoveAll", "rNBr2J6", "tvSelectedHeader", "gWHlGdCk", "tvContactsHeader", "Landroid/widget/LinearLayout;", "mmRtg", "Landroid/widget/LinearLayout;", "errorLayout", "iAc5tE", "tvErrorMessage", "Lcom/paytm/android/chat/contact/ChatFastScrollerLinearLayout;", "jjhZYMmG", "Lcom/paytm/android/chat/contact/ChatFastScrollerLinearLayout;", "fastScroller", "Landroidx/recyclerview/widget/U080F;", "xDFeab8G", "Landroidx/recyclerview/widget/U080F;", "smoothScroller", "Landroidx/recyclerview/widget/LinearLayoutManager;", "kTQyJgB", "Landroidx/recyclerview/widget/LinearLayoutManager;", "linearLayoutManager", "Lg2/RFQ3AA8;", "qfNLGfG", "Lg2/RFQ3AA8;", "contactsSelectionAdapter", "Lg2/Gyx10a;", "iKLSkMU1", "Lg2/Gyx10a;", "selectedContactAdapter", "Lkotlinx/coroutines/IDClkQ0;", "pl7gz", "Lkotlinx/coroutines/IDClkQ0;", "searchJob", "MY3jR", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class APCAddMembersActivity extends APCBaseActivity<M2.MY3jR, VPCContactSelectionVM, Y2.JQAVH> implements g2.Gyx10a.MY3jR, g2.RFQ3AA8.AAnYcst {

    /* JADX INFO: renamed from: dUMDR3, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int utI2b6 = 8;

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public Button btAddMembers;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public RecyclerView rvSelectedContacts;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public com.paytm.android.chat.managers.syncing.MY3jR syncManager;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public ConstraintLayout clSearch;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public RoboTextView tvContactsHeader;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public AppBarLayout appBarLayout;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public EditText etSearch;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public RoboTextView tvErrorMessage;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public p186g2.Gyx10a selectedContactAdapter;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public TextView tvNoContactsDesc;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public ChatFastScrollerLinearLayout fastScroller;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public ConstraintLayout constraint;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public LinearLayoutManager linearLayoutManager;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public RecyclerView rvContacts;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public LinearLayout errorLayout;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public Toolbar toolbar;

    /* JADX INFO: renamed from: pl7gz, reason: from kotlin metadata */
    public IDClkQ0 searchJob;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public int numberOfOtherMembersAllowed;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public p186g2.RFQ3AA8 contactsSelectionAdapter;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public RoboTextView tvSelectedHeader;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public com.paytm.android.chat.contact.GU39Hcg contactsManager;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public ImageView ivClear;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public RoboTextView tvRemoveAll;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public ConstraintLayout layoutNoSearchResults;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public Snackbar snackbar;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public androidx.recyclerview.widget.U080F smoothScroller;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public R2.N1vNRFSd analyticsManager;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final Lazy binding = p341l3.LNd998w.aXYSYCVY(this, RFQ3AA8.INSTANCE);

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final Lazy viewModel = new D4KLUvX(Reflection.getOrCreateKotlinClass(VPCContactSelectionVM.class), new com.paytm.android.chat.base.RFQ3AA8(this), new com.paytm.android.chat.base.LNd998w(this), null, 8, null);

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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ String $query;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(String str, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$query = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return APCAddMembersActivity.this.new GU39Hcg(this.$query, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(200L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            APCAddMembersActivity.this.xINpNt2d().zqwV0(this.$query);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements ChatFastScrollerLinearLayout.MY3jR {
        public LNd998w() {
        }

        @Override // com.paytm.android.chat.contact.ChatFastScrollerLinearLayout.MY3jR
        public void eszJ2B0a(String data) {
            Intrinsics.checkNotNullParameter(data, "data");
            APCAddMembersActivity.this.ajI4U(data);
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.chat.activity.groups.APCAddMembersActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(Activity activity, String channelUrl, int i10) {
            Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
            if (activity != null) {
                Intent intent = new Intent(activity, (Class<?>) APCAddMembersActivity.class);
                intent.putExtra("CHANNEL_URL", channelUrl);
                intent.putExtra("NO_MEMBERS_ALLOWED", i10);
                activity.startActivity(intent);
            }
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends androidx.recyclerview.widget.U080F {
        public N1vNRFSd(APCAddMembersActivity aPCAddMembersActivity) {
            super(aPCAddMembersActivity);
        }

        @Override // androidx.recyclerview.widget.U080F
        public int getVerticalSnapPreference() {
            return -1;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 extends FunctionReferenceImpl implements Function1 {
        public static final RFQ3AA8 INSTANCE = new RFQ3AA8();

        public RFQ3AA8() {
            super(1, M2.MY3jR.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/paytm/android/chat/databinding/ChatActivityContactsSelectionBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final M2.MY3jR invoke(LayoutInflater p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return M2.MY3jR.eLbhX59K(p10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            W7Cnq5 w7Cnq5 = APCAddMembersActivity.this.new W7Cnq5(continuation);
            w7Cnq5.L$0 = obj;
            return w7Cnq5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            ChatFastScrollerLinearLayout chatFastScrollerLinearLayout = null;
            if (str == null || StringsKt.isBlank(str)) {
                ImageView imageView = APCAddMembersActivity.this.ivClear;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivClear");
                    imageView = null;
                }
                com.paytm.android.chat.Bv3FS.qLLw0g(imageView);
                ChatFastScrollerLinearLayout chatFastScrollerLinearLayout2 = APCAddMembersActivity.this.fastScroller;
                if (chatFastScrollerLinearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fastScroller");
                } else {
                    chatFastScrollerLinearLayout = chatFastScrollerLinearLayout2;
                }
                com.paytm.android.chat.Bv3FS.nyeBEo(chatFastScrollerLinearLayout);
            } else {
                ImageView imageView2 = APCAddMembersActivity.this.ivClear;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivClear");
                    imageView2 = null;
                }
                com.paytm.android.chat.Bv3FS.nyeBEo(imageView2);
                ChatFastScrollerLinearLayout chatFastScrollerLinearLayout3 = APCAddMembersActivity.this.fastScroller;
                if (chatFastScrollerLinearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fastScroller");
                } else {
                    chatFastScrollerLinearLayout = chatFastScrollerLinearLayout3;
                }
                com.paytm.android.chat.Bv3FS.qLLw0g(chatFastScrollerLinearLayout);
            }
            APCAddMembersActivity.this.xINpNt2d().zqwV0(str);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends RecyclerView.AXWzg4r {
        public XbU7b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            String strIvfTYNl;
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i10, i11);
            RecyclerView.VI3TfJlk layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
            int iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
            ChatFastScrollerLinearLayout chatFastScrollerLinearLayout = APCAddMembersActivity.this.fastScroller;
            ChatFastScrollerLinearLayout chatFastScrollerLinearLayout2 = null;
            if (chatFastScrollerLinearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fastScroller");
                chatFastScrollerLinearLayout = null;
            }
            if (chatFastScrollerLinearLayout.getVisibility() == 0) {
                p186g2.RFQ3AA8 rfq3aa8 = APCAddMembersActivity.this.contactsSelectionAdapter;
                if (rfq3aa8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contactsSelectionAdapter");
                    rfq3aa8 = null;
                }
                if (rfq3aa8.getCurrentList().size() != 0) {
                    p186g2.RFQ3AA8 rfq3aa9 = APCAddMembersActivity.this.contactsSelectionAdapter;
                    if (rfq3aa9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("contactsSelectionAdapter");
                        rfq3aa9 = null;
                    }
                    if (iFindLastCompletelyVisibleItemPosition < rfq3aa9.getCurrentList().size() - 1) {
                        p186g2.RFQ3AA8 rfq3aa10 = APCAddMembersActivity.this.contactsSelectionAdapter;
                        if (rfq3aa10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("contactsSelectionAdapter");
                            rfq3aa10 = null;
                        }
                        List currentList = rfq3aa10.getCurrentList();
                        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
                        com.paytm.android.chat.contact.LNd998w lNd998w = (com.paytm.android.chat.contact.LNd998w) CollectionsKt.getOrNull(currentList, iFindFirstCompletelyVisibleItemPosition);
                        String strTake = (lNd998w == null || (strIvfTYNl = lNd998w.ivfTYNl()) == null) ? null : StringsKt.take(strIvfTYNl, 1);
                        if (strTake != null) {
                            ChatFastScrollerLinearLayout chatFastScrollerLinearLayout3 = APCAddMembersActivity.this.fastScroller;
                            if (chatFastScrollerLinearLayout3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("fastScroller");
                            } else {
                                chatFastScrollerLinearLayout2 = chatFastScrollerLinearLayout3;
                            }
                            chatFastScrollerLinearLayout2.eszJ2B0a(strTake);
                        }
                    }
                }
            }
        }
    }

    public static final void aYNvW(APCAddMembersActivity aPCAddMembersActivity, View view, boolean z10) {
        if (z10) {
            aPCAddMembersActivity.v8p4FNN();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ajI4U(String name) {
        xINpNt2d().m8rcW6(name);
    }

    public static final void fl0uGCpi(APCAddMembersActivity aPCAddMembersActivity, View view) {
        aPCAddMembersActivity.clearSearch();
    }

    public static final void gYrer6(APCAddMembersActivity aPCAddMembersActivity, View view) {
        aPCAddMembersActivity.xINpNt2d().o8XBpFs();
    }

    public static /* synthetic */ void hbAvDA5(APCAddMembersActivity aPCAddMembersActivity, String str, com.paytm.android.chat.utils.UjGBKKw ujGBKKw, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            ujGBKKw = com.paytm.android.chat.utils.UjGBKKw.INFO;
        }
        aPCAddMembersActivity.h8vFiYqL(str, ujGBKKw);
    }

    public static final void idA9qq(APCAddMembersActivity aPCAddMembersActivity, View view) {
        aPCAddMembersActivity.onBackPressed();
    }

    private final void jbJcSKo() {
        RecyclerView recyclerView = this.rvContacts;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvContacts");
            recyclerView = null;
        }
        recyclerView.addOnScrollListener(new XbU7b());
    }

    public static final boolean jm5yZfKh(final APCAddMembersActivity aPCAddMembersActivity, int i10) {
        LinearLayoutManager linearLayoutManager = aPCAddMembersActivity.linearLayoutManager;
        RecyclerView recyclerView = null;
        if (linearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearLayoutManager");
            linearLayoutManager = null;
        }
        linearLayoutManager.scrollToPosition(i10);
        RecyclerView recyclerView2 = aPCAddMembersActivity.rvContacts;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvContacts");
        } else {
            recyclerView = recyclerView2;
        }
        return recyclerView.post(new Runnable() { // from class: com.paytm.android.chat.activity.groups.Lx1jI
            @Override // java.lang.Runnable
            public final void run() {
                APCAddMembersActivity.qg4zObi(this.njNibPNp);
            }
        });
    }

    private final void jpIDt(final int index) {
        LinearLayoutManager linearLayoutManager = this.linearLayoutManager;
        androidx.recyclerview.widget.U080F u080f = null;
        if (linearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearLayoutManager");
            linearLayoutManager = null;
        }
        linearLayoutManager.scrollToPosition(index);
        androidx.recyclerview.widget.U080F u080f2 = this.smoothScroller;
        if (u080f2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("smoothScroller");
        } else {
            u080f = u080f2;
        }
        u080f.setTargetPosition(index);
        AppUtilKt.kOOHmYh("RvSearch", new Function0() { // from class: com.paytm.android.chat.activity.groups.JQAVH
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(APCAddMembersActivity.jm5yZfKh(this.njNibPNp, index));
            }
        });
    }

    public static final Unit kZTVc(APCAddMembersActivity aPCAddMembersActivity) {
        aPCAddMembersActivity.pWVfDNv();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:28:0x0076  */
    public static final void mOqPmzTu(Y2.JQAVH jqavh, APCAddMembersActivity aPCAddMembersActivity) {
        String string;
        LinearLayout linearLayout;
        List listAXYSYCVY = ((Y2.JQAVH.VI3TfJlk) jqavh).aXYSYCVY();
        if (listAXYSYCVY.isEmpty()) {
            aPCAddMembersActivity.nQhc4EwB();
        } else {
            aPCAddMembersActivity.ymaVJO();
            RoboTextView roboTextView = aPCAddMembersActivity.tvSelectedHeader;
            LinearLayout linearLayout2 = null;
            if (roboTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSelectedHeader");
                roboTextView = null;
            }
            Resources resources = aPCAddMembersActivity.getResources();
            if (resources == null || (string = resources.getString(com.paytm.android.chat.LksRT6.chat_selected_member_header, Integer.valueOf(listAXYSYCVY.size()), Integer.valueOf(aPCAddMembersActivity.numberOfOtherMembersAllowed))) == null) {
                string = "";
            }
            roboTextView.setText(string);
            List list = listAXYSYCVY;
            if ((list instanceof Collection) && list.isEmpty()) {
                linearLayout = aPCAddMembersActivity.errorLayout;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("errorLayout");
                } else {
                    linearLayout2 = linearLayout;
                }
                com.paytm.android.chat.Bv3FS.qLLw0g(linearLayout2);
            } else {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    if (!((com.paytm.android.chat.contact.XbU7b) it2.next()).isValidUser()) {
                    }
                }
                linearLayout = aPCAddMembersActivity.errorLayout;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("errorLayout");
                } else {
                    linearLayout2 = linearLayout;
                }
                com.paytm.android.chat.Bv3FS.qLLw0g(linearLayout2);
            }
        }
        aPCAddMembersActivity.jMJwZ();
    }

    public static final void oXeC8(Y2.JQAVH jqavh, APCAddMembersActivity aPCAddMembersActivity) {
        if (((Y2.Jg4Z0Io9) jqavh).aXYSYCVY()) {
            RecyclerView recyclerView = aPCAddMembersActivity.rvContacts;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvContacts");
                recyclerView = null;
            }
            recyclerView.scrollToPosition(0);
        }
    }

    public static final void pShAnnp(APCAddMembersActivity aPCAddMembersActivity, View view) {
        aPCAddMembersActivity.xcLzV().rjljd6i("group-profile-screen", R2.W7Cnq5.ADD_MEMBER_CTA_CLICK, String.valueOf(aPCAddMembersActivity.xINpNt2d().lJEvO()));
        aPCAddMembersActivity.xINpNt2d().lRish();
    }

    private final void pWVfDNv() {
        uvpAZ();
        EditText editText = this.etSearch;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearch");
            editText = null;
        }
        String string = editText.getText().toString();
        if (StringsKt.isBlank(string)) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new GU39Hcg(string, null), 3, null);
    }

    public static final void qg4zObi(final APCAddMembersActivity aPCAddMembersActivity) {
        AppUtilKt.kOOHmYh("RvSearchPostExecute", new Function0() { // from class: com.paytm.android.chat.activity.groups.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return APCAddMembersActivity.rezJjFJo(this.njNibPNp);
            }
        });
    }

    public static final Unit rezJjFJo(APCAddMembersActivity aPCAddMembersActivity) {
        LinearLayoutManager linearLayoutManager = aPCAddMembersActivity.linearLayoutManager;
        androidx.recyclerview.widget.U080F u080f = null;
        if (linearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearLayoutManager");
            linearLayoutManager = null;
        }
        androidx.recyclerview.widget.U080F u080f2 = aPCAddMembersActivity.smoothScroller;
        if (u080f2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("smoothScroller");
        } else {
            u080f = u080f2;
        }
        linearLayoutManager.startSmoothScroll(u080f);
        return Unit.INSTANCE;
    }

    private final void uvpAZ() {
        xINpNt2d().aaT6EaG();
    }

    public final boolean bHQIPFRl() {
        return xINpNt2d().lJEvO() != this.numberOfOtherMembersAllowed;
    }

    public final void cVesuPTl() {
        this.constraint = (ConstraintLayout) findViewById(com.paytm.android.chat.JmXmcSi.constraint);
        Toolbar toolbar = (Toolbar) findViewById(com.paytm.android.chat.JmXmcSi.toolbar);
        this.toolbar = toolbar;
        RoboTextView roboTextView = null;
        if (toolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            toolbar = null;
        }
        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.chat.activity.groups.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                APCAddMembersActivity.idA9qq(this.njNibPNp, view);
            }
        });
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.gA0EO(true);
        }
        Button button = (Button) findViewById(com.paytm.android.chat.JmXmcSi.btnAddMembers);
        this.btAddMembers = button;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btAddMembers");
            button = null;
        }
        com.paytm.android.chat.Bv3FS.nyeBEo(button);
        AppBarLayout appBarLayout = (AppBarLayout) findViewById(com.paytm.android.chat.JmXmcSi.appBarLayout);
        this.appBarLayout = appBarLayout;
        if (appBarLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
            appBarLayout = null;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(appBarLayout.getContext());
        int i10 = com.paytm.android.chat.Jg4Z0Io9.chat_search_and_selected_contacts;
        AppBarLayout appBarLayout2 = this.appBarLayout;
        if (appBarLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
            appBarLayout2 = null;
        }
        View viewInflate = layoutInflaterFrom.inflate(i10, (ViewGroup) appBarLayout2, false);
        AppBarLayout appBarLayout3 = this.appBarLayout;
        if (appBarLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appBarLayout");
            appBarLayout3 = null;
        }
        appBarLayout3.addView(viewInflate);
        this.clSearch = (ConstraintLayout) viewInflate.findViewById(com.paytm.android.chat.JmXmcSi.clSearch);
        this.etSearch = (EditText) viewInflate.findViewById(com.paytm.android.chat.JmXmcSi.etSearch);
        this.ivClear = (ImageView) viewInflate.findViewById(com.paytm.android.chat.JmXmcSi.ivClear);
        this.rvSelectedContacts = (RecyclerView) viewInflate.findViewById(com.paytm.android.chat.JmXmcSi.rvSelectedContacts);
        this.tvContactsHeader = (RoboTextView) viewInflate.findViewById(com.paytm.android.chat.JmXmcSi.tvContactsHeader);
        RoboTextView roboTextView2 = (RoboTextView) viewInflate.findViewById(com.paytm.android.chat.JmXmcSi.tvSelectedHeader);
        this.tvSelectedHeader = roboTextView2;
        if (roboTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSelectedHeader");
            roboTextView2 = null;
        }
        com.paytm.android.chat.Bv3FS.qLLw0g(roboTextView2);
        this.tvRemoveAll = (RoboTextView) viewInflate.findViewById(com.paytm.android.chat.JmXmcSi.tvRemoveAll);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(com.paytm.android.chat.JmXmcSi.errorLayout);
        this.errorLayout = linearLayout;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorLayout");
            linearLayout = null;
        }
        linearLayout.setBackground(com.paytm.android.chat.utils.VVpVRy.eszJ2B0a(fc6oya3h.RFQ3AA8.eLbhX59K(this, com.paytm.android.chat.NUIvmoc.color_fff8e1), Float.valueOf(24.0f)));
        this.tvErrorMessage = (RoboTextView) viewInflate.findViewById(com.paytm.android.chat.JmXmcSi.tvErrorMessage);
        FrameLayout frameLayout = (FrameLayout) findViewById(com.paytm.android.chat.JmXmcSi.flContacts);
        frameLayout.removeAllViews();
        LayoutInflater.from(frameLayout.getContext()).inflate(com.paytm.android.chat.Jg4Z0Io9.chat_contacts_list, (ViewGroup) frameLayout, true);
        this.linearLayoutManager = new LinearLayoutManager(this);
        RecyclerView recyclerView = (RecyclerView) frameLayout.findViewById(com.paytm.android.chat.JmXmcSi.rvContacts);
        this.rvContacts = recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvContacts");
            recyclerView = null;
        }
        LinearLayoutManager linearLayoutManager = this.linearLayoutManager;
        if (linearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearLayoutManager");
            linearLayoutManager = null;
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        this.fastScroller = (ChatFastScrollerLinearLayout) frameLayout.findViewById(com.paytm.android.chat.JmXmcSi.fast_scroller);
        this.tvNoContactsDesc = (TextView) frameLayout.findViewById(com.paytm.android.chat.JmXmcSi.tvNoResultsDesc);
        this.layoutNoSearchResults = (ConstraintLayout) frameLayout.findViewById(com.paytm.android.chat.JmXmcSi.layoutNoSearchResults);
        TextView textView = this.tvNoContactsDesc;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNoContactsDesc");
            textView = null;
        }
        textView.setText(getString(com.paytm.android.chat.LksRT6.chat_this_paytm_contact_does_not_exist_in_your_phonebook));
        EditText editText = this.etSearch;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearch");
            editText = null;
        }
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.paytm.android.chat.activity.groups.LNd998w
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                APCAddMembersActivity.aYNvW(this.njNibPNp, view, z10);
            }
        });
        RoboTextView roboTextView3 = this.tvContactsHeader;
        if (roboTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvContactsHeader");
        } else {
            roboTextView = roboTextView3;
        }
        roboTextView.setText(getString(com.paytm.android.chat.LksRT6.chat_contacts_on_paytm));
    }

    public final void clearSearch() {
        EditText editText = this.etSearch;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearch");
            editText = null;
        }
        if (editText.length() > 0) {
            EditText editText3 = this.etSearch;
            if (editText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSearch");
            } else {
                editText2 = editText3;
            }
            editText2.setText("");
        }
    }

    public final void d2pAT() {
        p126e3.RFQ3AA8.zDWsfFRp(this, "group-profile-screen", new Function0() { // from class: com.paytm.android.chat.activity.groups.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return APCAddMembersActivity.kZTVc(this.njNibPNp);
            }
        }, null, null, 24, null);
    }

    @Override // com.paytm.android.chat.base.APCBaseActivity
    /* JADX INFO: renamed from: dJso1, reason: merged with bridge method [inline-methods] */
    public M2.MY3jR xDFeab8G() {
        return (M2.MY3jR) this.binding.getValue();
    }

    @Override // com.paytm.android.chat.base.APCBaseActivity
    public void dUMDR3() {
        cVesuPTl();
        pnM8H();
        lCjgB6Qn();
        initClickListeners();
        jbJcSKo();
    }

    @Override // g2.Gyx10a.MY3jR
    public void gOqrBax(com.paytm.android.chat.contact.XbU7b chatContactItemModel) {
        Intrinsics.checkNotNullParameter(chatContactItemModel, "chatContactItemModel");
        VPCContactSelectionVM vPCContactSelectionVMXINpNt2d = xINpNt2d();
        EditText editText = this.etSearch;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearch");
            editText = null;
        }
        Editable text = editText.getText();
        vPCContactSelectionVMXINpNt2d.eeGvX4e(text != null ? text.toString() : null, chatContactItemModel);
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

    public final void h8vFiYqL(String message, com.paytm.android.chat.utils.UjGBKKw variant) {
        Snackbar snackbar = this.snackbar;
        if (snackbar != null) {
            snackbar.eImdmIyv();
        }
        ConstraintLayout constraintLayout = this.constraint;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("constraint");
            constraintLayout = null;
        }
        Snackbar snackbarAXYSYCVY = com.paytm.android.chat.utils.I1KGSb0S.aXYSYCVY(constraintLayout, this, message, variant, false, -1, 16, null);
        this.snackbar = snackbarAXYSYCVY;
        if (snackbarAXYSYCVY != null) {
            snackbarAXYSYCVY.kOOHmYh();
        }
    }

    public final void initClickListeners() {
        RoboTextView roboTextView = this.tvRemoveAll;
        Button button = null;
        if (roboTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRemoveAll");
            roboTextView = null;
        }
        roboTextView.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.chat.activity.groups.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                APCAddMembersActivity.gYrer6(this.njNibPNp, view);
            }
        });
        Button button2 = this.btAddMembers;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btAddMembers");
        } else {
            button = button2;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.chat.activity.groups.HicDZW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                APCAddMembersActivity.pShAnnp(this.njNibPNp, view);
            }
        });
    }

    public final void jMJwZ() {
        Button button = this.btAddMembers;
        RecyclerView recyclerView = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btAddMembers");
            button = null;
        }
        RecyclerView recyclerView2 = this.rvSelectedContacts;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSelectedContacts");
        } else {
            recyclerView = recyclerView2;
        }
        RecyclerView.GU39Hcg adapter = recyclerView.getAdapter();
        boolean z10 = false;
        if (adapter != null && adapter.getItemCount() == 0) {
            z10 = true;
        }
        button.setEnabled(!z10);
        if (z10) {
            button.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, com.paytm.android.chat.NUIvmoc.chat_color_38101010));
        } else {
            button.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, com.paytm.android.chat.NUIvmoc.white));
        }
    }

    public final void lCjgB6Qn() {
        ConstraintLayout constraintLayout = this.clSearch;
        ImageView imageView = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clSearch");
            constraintLayout = null;
        }
        constraintLayout.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(this, com.paytm.android.chat.AXWzg4r.chat_shape_friend_search));
        IDClkQ0 iDClkQ0 = this.searchJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        EditText editText = this.etSearch;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearch");
            editText = null;
        }
        this.searchJob = kotlinx.coroutines.flow.Lx1jI.ydGaB1bU(kotlinx.coroutines.flow.Lx1jI.rrOpSI(kotlinx.coroutines.flow.Lx1jI.rJCQt16(com.paytm.android.chat.Bv3FS.osx7Pl0E(editText, 0L, 1, null)), new W7Cnq5(null)), androidx.lifecycle.IMpOqqn.eszJ2B0a(this));
        ImageView imageView2 = this.ivClear;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClear");
        } else {
            imageView = imageView2;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.chat.activity.groups.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                APCAddMembersActivity.fl0uGCpi(this.njNibPNp, view);
            }
        });
    }

    @Override // com.paytm.android.chat.base.APCBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        IDClkQ0 iDClkQ0 = this.searchJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        super.onDestroy();
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Toolbar toolbar = this.toolbar;
        Toolbar toolbar2 = null;
        if (toolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            toolbar = null;
        }
        toolbar.setTitle(getString(com.paytm.android.chat.LksRT6.chat_add_members));
        Toolbar toolbar3 = this.toolbar;
        if (toolbar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
        } else {
            toolbar2 = toolbar3;
        }
        toolbar2.setSubtitle("");
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        if (p497q7.VX4rr.eLbhX59K(this)) {
            pWVfDNv();
        } else {
            d2pAT();
        }
        p186g2.Gyx10a gyx10a = this.selectedContactAdapter;
        if (gyx10a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedContactAdapter");
            gyx10a = null;
        }
        gyx10a.rjljd6i(this);
    }

    public final void pnM8H() {
        String[] stringArray;
        this.contactsSelectionAdapter = new p186g2.RFQ3AA8(this, vo5p9AUA());
        this.selectedContactAdapter = new p186g2.Gyx10a(vo5p9AUA());
        RecyclerView recyclerView = this.rvContacts;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvContacts");
            recyclerView = null;
        }
        recyclerView.setHasFixedSize(true);
        RecyclerView recyclerView3 = this.rvContacts;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvContacts");
            recyclerView3 = null;
        }
        RecyclerView.VVpVRy itemAnimator = recyclerView3.getItemAnimator();
        if (itemAnimator instanceof androidx.recyclerview.widget.LksRT6) {
            ((androidx.recyclerview.widget.LksRT6) itemAnimator).yiLiUsMh(false);
        }
        RecyclerView recyclerView4 = this.rvContacts;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvContacts");
            recyclerView4 = null;
        }
        p186g2.RFQ3AA8 rfq3aa8 = this.contactsSelectionAdapter;
        if (rfq3aa8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contactsSelectionAdapter");
            rfq3aa8 = null;
        }
        recyclerView4.setAdapter(rfq3aa8);
        Resources resources = getResources();
        int dimension = resources != null ? (int) resources.getDimension(com.paytm.android.chat.O5Z56VT6.dimen_16dp) : 0;
        Resources resources2 = getResources();
        int dimension2 = resources2 != null ? (int) resources2.getDimension(com.paytm.android.chat.O5Z56VT6.dimen_8dp) : 0;
        RecyclerView recyclerView5 = this.rvSelectedContacts;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSelectedContacts");
            recyclerView5 = null;
        }
        androidx.recyclerview.widget.HicDZW hicDZW = new androidx.recyclerview.widget.HicDZW();
        hicDZW.bsO5Vo(50L);
        hicDZW.sMxPLer(0L);
        hicDZW.eImdmIyv(80L);
        hicDZW.mK94T(50L);
        recyclerView5.setItemAnimator(hicDZW);
        RecyclerView recyclerView6 = this.rvSelectedContacts;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSelectedContacts");
            recyclerView6 = null;
        }
        recyclerView6.addItemDecoration(new com.paytm.android.chat.utils.RkdvoZ(dimension, dimension2, 0, dimension2, 0, dimension));
        RecyclerView recyclerView7 = this.rvSelectedContacts;
        if (recyclerView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSelectedContacts");
            recyclerView7 = null;
        }
        p186g2.Gyx10a gyx10a = this.selectedContactAdapter;
        if (gyx10a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedContactAdapter");
            gyx10a = null;
        }
        recyclerView7.setAdapter(gyx10a);
        ChatFastScrollerLinearLayout chatFastScrollerLinearLayout = this.fastScroller;
        if (chatFastScrollerLinearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastScroller");
            chatFastScrollerLinearLayout = null;
        }
        RecyclerView recyclerView8 = this.rvContacts;
        if (recyclerView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvContacts");
        } else {
            recyclerView2 = recyclerView8;
        }
        Resources resources3 = getResources();
        if (resources3 == null || (stringArray = resources3.getStringArray(com.paytm.android.chat.VI3TfJlk.chat_module_alphabet_array)) == null) {
            stringArray = new String[0];
        }
        chatFastScrollerLinearLayout.setUpWithRecyclerView(recyclerView2, stringArray, new LNd998w());
        this.smoothScroller = new N1vNRFSd(this);
    }

    @Override // g2.RFQ3AA8.AAnYcst
    public void rJCQt16(com.paytm.android.chat.contact.LNd998w model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Boolean boolZPJpxWz = model.zPJpxWz();
        boolean zBooleanValue = boolZPJpxWz != null ? boolZPJpxWz.booleanValue() : false;
        EditText editText = null;
        if (!bHQIPFRl() && !zBooleanValue) {
            String string = getString(com.paytm.android.chat.LksRT6.chat_maximum_members_selected);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            hbAvDA5(this, string, null, 2, null);
            return;
        }
        R2.N1vNRFSd n1vNRFSdXcLzV = xcLzV();
        R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.SEARCH_RESULT_CLICK;
        EditText editText2 = this.etSearch;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearch");
            editText2 = null;
        }
        String string2 = editText2.getText().toString();
        EditText editText3 = this.etSearch;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSearch");
        } else {
            editText = editText3;
        }
        n1vNRFSdXcLzV.rjljd6i("group-profile-screen", w7Cnq5, string2, String.valueOf(editText.getText().toString().length()));
        xINpNt2d().kYt7w(model);
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity
    /* JADX INFO: renamed from: sKXAQ1t, reason: merged with bridge method [inline-methods] */
    public VPCContactSelectionVM xINpNt2d() {
        return (VPCContactSelectionVM) this.viewModel.getValue();
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity
    public void sRtu3PUY() {
        N2.MY3jR.eszJ2B0a().bsO5Vo(this);
        VPCContactSelectionVM vPCContactSelectionVMXINpNt2d = xINpNt2d();
        String stringExtra = getIntent().getStringExtra("CHANNEL_URL");
        if (stringExtra == null) {
            throw new IllegalArgumentException("Pass channel url");
        }
        vPCContactSelectionVMXINpNt2d.jcL6PiUV(stringExtra);
        this.numberOfOtherMembersAllowed = getIntent().getIntExtra("NO_MEMBERS_ALLOWED", 10);
    }

    public final void v8p4FNN() {
        xcLzV().rjljd6i("group-profile-screen", R2.W7Cnq5.SEARCH_ICON_CLICK, new String[0]);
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

    public final R2.N1vNRFSd xcLzV() {
        R2.N1vNRFSd n1vNRFSd = this.analyticsManager;
        if (n1vNRFSd != null) {
            return n1vNRFSd;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsManager");
        return null;
    }

    public final void ymaVJO() {
        RoboTextView roboTextView = this.tvRemoveAll;
        RecyclerView recyclerView = null;
        if (roboTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRemoveAll");
            roboTextView = null;
        }
        com.paytm.android.chat.Bv3FS.nyeBEo(roboTextView);
        RoboTextView roboTextView2 = this.tvSelectedHeader;
        if (roboTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSelectedHeader");
            roboTextView2 = null;
        }
        com.paytm.android.chat.Bv3FS.nyeBEo(roboTextView2);
        RecyclerView recyclerView2 = this.rvSelectedContacts;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvSelectedContacts");
        } else {
            recyclerView = recyclerView2;
        }
        com.paytm.android.chat.Bv3FS.nyeBEo(recyclerView);
    }

    @Override // com.paytm.android.chat.base.APCBaseActivity
    /* JADX INFO: renamed from: z8FYmQ, reason: merged with bridge method [inline-methods] */
    public void utI2b6(final Y2.JQAVH state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Button button = null;
        p186g2.Gyx10a gyx10a = null;
        p186g2.RFQ3AA8 rfq3aa8 = null;
        ConstraintLayout constraintLayout = null;
        ConstraintLayout constraintLayout2 = null;
        RoboTextView roboTextView = null;
        Button button2 = null;
        if (state instanceof Y2.JQAVH.VI3TfJlk) {
            clearSearch();
            p186g2.Gyx10a gyx10a2 = this.selectedContactAdapter;
            if (gyx10a2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectedContactAdapter");
            } else {
                gyx10a = gyx10a2;
            }
            gyx10a.submitList(((Y2.JQAVH.VI3TfJlk) state).aXYSYCVY(), new Runnable() { // from class: com.paytm.android.chat.activity.groups.XbU7b
                @Override // java.lang.Runnable
                public final void run() {
                    APCAddMembersActivity.mOqPmzTu(state, this);
                }
            });
            return;
        }
        if (state instanceof Y2.Jg4Z0Io9) {
            p186g2.RFQ3AA8 rfq3aa9 = this.contactsSelectionAdapter;
            if (rfq3aa9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contactsSelectionAdapter");
            } else {
                rfq3aa8 = rfq3aa9;
            }
            rfq3aa8.submitList(((Y2.Jg4Z0Io9) state).eszJ2B0a(), new Runnable() { // from class: com.paytm.android.chat.activity.groups.W7Cnq5
                @Override // java.lang.Runnable
                public final void run() {
                    APCAddMembersActivity.oXeC8(state, this);
                }
            });
            return;
        }
        if (state instanceof Y2.JQAVH.SFMiYa) {
            Y2.JQAVH.SFMiYa sFMiYa = (Y2.JQAVH.SFMiYa) state;
            xINpNt2d().mbqfW(sFMiYa.eLbhX59K(), sFMiYa.aXYSYCVY());
            RoboTextView roboTextView2 = this.tvContactsHeader;
            if (roboTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvContactsHeader");
                roboTextView2 = null;
            }
            roboTextView2.setText(sFMiYa.eszJ2B0a() ? getString(com.paytm.android.chat.LksRT6.chat_search_results_from_contacts) : getString(com.paytm.android.chat.LksRT6.chat_contacts_on_paytm));
            if (sFMiYa.aXYSYCVY().isEmpty()) {
                ConstraintLayout constraintLayout3 = this.layoutNoSearchResults;
                if (constraintLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutNoSearchResults");
                } else {
                    constraintLayout = constraintLayout3;
                }
                com.paytm.android.chat.Bv3FS.nyeBEo(constraintLayout);
                return;
            }
            ConstraintLayout constraintLayout4 = this.layoutNoSearchResults;
            if (constraintLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutNoSearchResults");
            } else {
                constraintLayout2 = constraintLayout4;
            }
            com.paytm.android.chat.Bv3FS.qLLw0g(constraintLayout2);
            return;
        }
        if (state instanceof Y2.LNd998w) {
            LinearLayout linearLayout = this.errorLayout;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("errorLayout");
                linearLayout = null;
            }
            com.paytm.android.chat.Bv3FS.nyeBEo(linearLayout);
            RoboTextView roboTextView3 = this.tvErrorMessage;
            if (roboTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvErrorMessage");
            } else {
                roboTextView = roboTextView3;
            }
            roboTextView.setText(((Y2.LNd998w) state).eszJ2B0a());
            return;
        }
        if (!(state instanceof Y2.JQAVH.VVpVRy)) {
            if (Intrinsics.areEqual(state, Y2.AAnYcst.eszJ2B0a)) {
                KeyboardUtils.hideKeyBoard(this);
                finish();
                return;
            } else if (state instanceof Y2.AXWzg4r) {
                jpIDt(((Y2.AXWzg4r) state).eszJ2B0a());
                return;
            } else {
                if (state instanceof Y2.JQAVH.Bv3FS) {
                    nimiGA().showSessionTimeOutAlert(this, null, null, new NetworkCustomError(), false, false);
                    return;
                }
                return;
            }
        }
        int i10 = AAnYcst.eszJ2B0a[((Y2.JQAVH.VVpVRy) state).eszJ2B0a().ordinal()];
        if (i10 == 1) {
            Button button3 = this.btAddMembers;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btAddMembers");
            } else {
                button = button3;
            }
            button.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, com.paytm.android.chat.NUIvmoc.chat_color_38101010));
            button.setEnabled(true);
            button.setClickable(true);
            qfNLGfG();
            return;
        }
        if (i10 != 2) {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            qfNLGfG();
            return;
        }
        Button button4 = this.btAddMembers;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btAddMembers");
        } else {
            button2 = button4;
        }
        button2.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, com.paytm.android.chat.NUIvmoc.white));
        button2.setEnabled(false);
        button2.setClickable(false);
        pLwVUFgf();
    }

    public final void nQhc4EwB() {
        RoboTextView roboTextView = this.tvRemoveAll;
        LinearLayout linearLayout = null;
        if (roboTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRemoveAll");
            roboTextView = null;
        }
        com.paytm.android.chat.Bv3FS.qLLw0g(roboTextView);
        RoboTextView roboTextView2 = this.tvSelectedHeader;
        if (roboTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(RMYshdd.SIkAODQIMFS);
            roboTextView2 = null;
        }
        com.paytm.android.chat.Bv3FS.qLLw0g(roboTextView2);
        LinearLayout linearLayout2 = this.errorLayout;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorLayout");
        } else {
            linearLayout = linearLayout2;
        }
        com.paytm.android.chat.Bv3FS.qLLw0g(linearLayout);
    }
}
