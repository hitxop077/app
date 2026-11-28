package com.paytm.android.chat.activity.groups;

import android.app.Activity;
import android.content.Intent;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.D4KLUvX;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;
import com.paytm.android.chat.activity.APCShareSplit;
import com.paytm.android.chat.activity.PaytmChatMainActivity;
import com.paytm.android.chat.base.APCBaseActivity;
import com.paytm.android.chat.bottomsheet.ChatRenameGroupBS;
import com.paytm.android.chat.data.models.messages.SplitDataBean;
import com.paytm.android.chat.view.AmountInputLayout;
import com.paytm.android.chat.viewmodels.ANdw3bYe;
import com.paytm.android.chat.viewmodels.VPCSplitDetailVM;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.utility.RoboTextView;
import java.io.Serializable;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p217h2.ShareSplitFilter;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 Á\u00012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012\b\u0012\u0004\u0012\u00020\u00060\u0005:\u0002Â\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\bJ\u000f\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\bJ\u000f\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\bJ\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\bJ!\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\tH\u0014¢\u0006\u0004\b#\u0010\bJ\u000f\u0010$\u001a\u00020\tH\u0014¢\u0006\u0004\b$\u0010\bJ\u0017\u0010&\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u0004H\u0014¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u00132\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u0019\u0010,\u001a\u00020\u00132\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b,\u0010+J\u0017\u0010/\u001a\u00020\u00132\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\tH\u0016¢\u0006\u0004\b1\u0010\bJ\u000f\u00102\u001a\u00020\tH\u0014¢\u0006\u0004\b2\u0010\bJ\u000f\u00103\u001a\u00020\u0006H\u0016¢\u0006\u0004\b3\u00104R\u001b\u00109\u001a\u00020\u00028TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001b\u0010=\u001a\u00020\u00038TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b:\u00106\u001a\u0004\b;\u0010<R\"\u0010D\u001a\u00020>8\u0010@\u0010X\u0091.¢\u0006\u0012\n\u0004\b$\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010L\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010T\u001a\u00020M8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010\\\u001a\u00020U8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u0016\u0010`\u001a\u00020]8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010d\u001a\u00020a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010h\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010l\u001a\u00020i8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010p\u001a\u00020m8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010t\u001a\u00020q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\br\u0010sR\u0016\u0010x\u001a\u00020u8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bv\u0010wR\u0016\u0010z\u001a\u00020u8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\by\u0010wR\u0016\u0010|\u001a\u00020u8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b{\u0010wR\u0016\u0010~\u001a\u00020u8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b}\u0010wR\u0019\u0010\u0082\u0001\u001a\u00020\u007f8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001c\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0083\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001a\u0010\u008a\u0001\u001a\u00030\u0087\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0018\u0010\u008c\u0001\u001a\u00020q8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010sR\u001a\u0010\u0090\u0001\u001a\u00030\u008d\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0019\u0010\u0093\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001b\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0092\u0001R\u001b\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0092\u0001R\u001a\u0010\u009b\u0001\u001a\u00030\u0098\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001a\u0010\u009f\u0001\u001a\u00030\u009c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u001b\u0010¢\u0001\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001b\u0010¤\u0001\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¡\u0001R\u0019\u0010§\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u0018\u0010¨\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b#\u0010¦\u0001R\u001b\u0010ª\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0001\u0010\u0092\u0001R\u001b\u0010¬\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010\u0092\u0001R\u001a\u0010°\u0001\u001a\u00030\u00ad\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u001a\u0010´\u0001\u001a\u00030±\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R\u0018\u0010¸\u0001\u001a\u00030µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R*\u0010À\u0001\u001a\u00030¹\u00018\u0010@\u0010X\u0091.¢\u0006\u0018\n\u0006\bº\u0001\u0010»\u0001\u001a\u0006\b¼\u0001\u0010½\u0001\"\u0006\b¾\u0001\u0010¿\u0001¨\u0006Ã\u0001"}, d2 = {"Lcom/paytm/android/chat/activity/groups/APCSplitDetailActivity;", "Lcom/paytm/android/chat/base/APCBaseActivity;", "LM2/W7Cnq5;", "Lcom/paytm/android/chat/viewmodels/VPCSplitDetailVM;", "LY2/AliKj1I;", "Lcom/paytm/android/chat/base/Lx1jI;", "Lcom/paytm/android/chat/viewmodels/ANdw3bYe;", "<init>", "()V", "", "lCjgB6Qn", "idA9qq", "jbJcSKo", "gYrer6", "pShAnnp", "z8FYmQ", "sKXAQ1t", "mOqPmzTu", "kZTVc", "", "isSplitNoteEditable", "jm5yZfKh", "(Z)V", "shouldShow", "cVesuPTl", "qg4zObi", "", "message", "Lcom/paytm/android/chat/utils/UjGBKKw;", p497q7.SFMiYa.INSURANCE_VARIENT, "jpIDt", "(Ljava/lang/String;Lcom/paytm/android/chat/utils/UjGBKKw;)V", "errorMsg", "oXeC8", "(Ljava/lang/String;)V", "dUMDR3", "sRtu3PUY", "state", "pWVfDNv", "(LY2/AliKj1I;)V", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "onPrepareOptionsMenu", "Landroid/view/MenuItem;", TooltipItemAddressModel.TYPE_ITEM, "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "onBackPressed", "onDestroy", "aYNvW", "()Lcom/paytm/android/chat/viewmodels/ANdw3bYe;", "xnFvJEz", "Lkotlin/Lazy;", "b1ifR025", "()LM2/W7Cnq5;", "binding", "cOkM2", "d2pAT", "()Lcom/paytm/android/chat/viewmodels/VPCSplitDetailVM;", "viewModel", "Lcom/paytm/android/chat/contact/GU39Hcg;", "Lcom/paytm/android/chat/contact/GU39Hcg;", "vo5p9AUA", "()Lcom/paytm/android/chat/contact/GU39Hcg;", "setContactsManager$imsdk_release", "(Lcom/paytm/android/chat/contact/GU39Hcg;)V", "contactsManager", "LR2/N1vNRFSd;", "ytgMq", "LR2/N1vNRFSd;", "qOG2riO", "()LR2/N1vNRFSd;", "setAnalyticsManager", "(LR2/N1vNRFSd;)V", "analyticsManager", "LS2/MY3jR;", "lw3QOa", "LS2/MY3jR;", "x1WJE9FH", "()LS2/MY3jR;", "setSessionManager", "(LS2/MY3jR;)V", "sessionManager", "Lcom/paytm/android/chat/GU39Hcg;", "qLTwSRg", "Lcom/paytm/android/chat/GU39Hcg;", "jLPNJQ", "()Lcom/paytm/android/chat/GU39Hcg;", "setGenericChatInteractionHelper", "(Lcom/paytm/android/chat/GU39Hcg;)V", "genericChatInteractionHelper", "Landroidx/appcompat/widget/Toolbar;", "kEFka3", "Landroidx/appcompat/widget/Toolbar;", "toolbar", "Lcom/google/android/material/appbar/AppBarLayout;", "nhkrxQ", "Lcom/google/android/material/appbar/AppBarLayout;", "appBarLayout", "Lcom/google/android/material/appbar/CollapsingToolbarLayout;", "gzG2nSGx", "Lcom/google/android/material/appbar/CollapsingToolbarLayout;", "collapsingToolbar", "Lcom/paytm/android/chat/view/AmountInputLayout;", "aunfN", "Lcom/paytm/android/chat/view/AmountInputLayout;", "amountInputLayout", "Lcom/google/android/material/textfield/TextInputEditText;", "lxTJQA", "Lcom/google/android/material/textfield/TextInputEditText;", "etSplitName", "Landroid/widget/TextView;", "c7YX1WU9", "Landroid/widget/TextView;", "tvAddDesc", "Lcom/paytm/utility/RoboTextView;", "unpHX", "Lcom/paytm/utility/RoboTextView;", "tvDetailsTotalNoOfMembers", "jac3rpKK", "tvSelectAllMarkAsPaid", "egwiL", "tvDeSelectAllMarkAsPaid", "hPPIn", "tvDetailsNoOfMembersPaid", "Landroidx/recyclerview/widget/RecyclerView;", "tEbMphw", "Landroidx/recyclerview/widget/RecyclerView;", "rvMembers", "Lcom/google/android/material/snackbar/Snackbar;", "vzUOf", "Lcom/google/android/material/snackbar/Snackbar;", "snackbar", "Landroidx/constraintlayout/widget/ConstraintLayout;", "tsE7SX", "Landroidx/constraintlayout/widget/ConstraintLayout;", "parentLayout", "rNBr2J6", "tvYouPaidTitle", "Landroid/widget/ImageView;", "gWHlGdCk", "Landroid/widget/ImageView;", "ivGreenTick", "mmRtg", "Ljava/lang/String;", "messageId", "iAc5tE", "splitName", "jjhZYMmG", "splitAmount", "Lcom/paytm/android/chat/activity/groups/TPlO3;", "xDFeab8G", "Lcom/paytm/android/chat/activity/groups/TPlO3;", "mode", "Lcom/paytm/android/chat/activity/groups/Q5YIo;", "kTQyJgB", "Lcom/paytm/android/chat/activity/groups/Q5YIo;", "source", "qfNLGfG", "Landroid/view/MenuItem;", "menuItemDone", "iKLSkMU1", "menuItemShare", "pl7gz", "Z", "isCreatorPresentInGroup", "isNewChannel", "utI2b6", "channelUrl", "qIFPdAS", "deeplinkSource", "", "rIHX3", "I", "splitDetailsFlow", "Lh2/Kuh1mAB7;", "rVVCuD", "Lh2/Kuh1mAB7;", "shareSplitFilter", "Lg2/LksRT6;", "jG3Kcwxd", "Lg2/LksRT6;", "splitPaymentDetailsAdapter", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "pLwVUFgf", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "gmzPK", "()Lcom/paytm/android/chat/managers/syncing/MY3jR;", "setSyncManager$imsdk_release", "(Lcom/paytm/android/chat/managers/syncing/MY3jR;)V", "syncManager", "x7Pg0Y", "MY3jR", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class APCSplitDetailActivity extends APCBaseActivity<M2.W7Cnq5, VPCSplitDetailVM, Y2.AliKj1I> implements com.paytm.android.chat.base.Lx1jI {
    public static p672w2.U080F fhDfH;
    public static com.paytm.android.chat.data.models.messages.HicDZW w8CBmK;
    public static com.paytm.android.chat.data.models.messages.Jg4Z0Io9 xKNXp;

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public AmountInputLayout amountInputLayout;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public TextView tvAddDesc;

    /* JADX INFO: renamed from: dUMDR3, reason: from kotlin metadata */
    public boolean isNewChannel;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public RoboTextView tvDeSelectAllMarkAsPaid;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public ImageView ivGreenTick;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public CollapsingToolbarLayout collapsingToolbar;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public RoboTextView tvDetailsNoOfMembersPaid;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public String splitName;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public MenuItem menuItemShare;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public RoboTextView tvSelectAllMarkAsPaid;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public String splitAmount;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public Toolbar toolbar;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public S2.MY3jR sessionManager;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public TextInputEditText etSplitName;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public String messageId;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public AppBarLayout appBarLayout;

    /* JADX INFO: renamed from: pLwVUFgf, reason: from kotlin metadata */
    public com.paytm.android.chat.managers.syncing.MY3jR syncManager;

    /* JADX INFO: renamed from: pl7gz, reason: from kotlin metadata */
    public boolean isCreatorPresentInGroup;

    /* JADX INFO: renamed from: qIFPdAS, reason: from kotlin metadata */
    public String deeplinkSource;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public com.paytm.android.chat.GU39Hcg genericChatInteractionHelper;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public MenuItem menuItemDone;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public TextView tvYouPaidTitle;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public com.paytm.android.chat.contact.GU39Hcg contactsManager;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public RecyclerView rvMembers;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public ConstraintLayout parentLayout;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public RoboTextView tvDetailsTotalNoOfMembers;

    /* JADX INFO: renamed from: utI2b6, reason: from kotlin metadata */
    public String channelUrl;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public Snackbar snackbar;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public R2.N1vNRFSd analyticsManager;

    /* JADX INFO: renamed from: x7Pg0Y, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int lMYBjm1Z = 8;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final Lazy binding = p341l3.LNd998w.aXYSYCVY(this, RFQ3AA8.INSTANCE);

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final Lazy viewModel = new D4KLUvX(Reflection.getOrCreateKotlinClass(VPCSplitDetailVM.class), new com.paytm.android.chat.base.RFQ3AA8(this), new com.paytm.android.chat.base.LNd998w(this), null, 8, null);

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public TPlO3 mode = TPlO3.SPLIT_FROM_CARD;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public Q5YIo source = Q5YIo.CHAT;

    /* JADX INFO: renamed from: rIHX3, reason: from kotlin metadata */
    public int splitDetailsFlow = 1001;

    /* JADX INFO: renamed from: rVVCuD, reason: from kotlin metadata */
    public ShareSplitFilter shareSplitFilter = new ShareSplitFilter(1, true);

    /* JADX INFO: renamed from: jG3Kcwxd, reason: from kotlin metadata */
    public final p186g2.LksRT6 splitPaymentDetailsAdapter = new p186g2.LksRT6();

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
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return APCSplitDetailActivity.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            APCSplitDetailActivity aPCSplitDetailActivity = APCSplitDetailActivity.this;
            aPCSplitDetailActivity.shareSplitFilter = aPCSplitDetailActivity.njNibPNp().jdF33N();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.chat.activity.groups.APCSplitDetailActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void aXYSYCVY(Companion companion, Activity activity, p672w2.U080F u080f, com.paytm.android.chat.data.models.messages.HicDZW hicDZW, Q5YIo q5YIo, boolean z10, int i10, Object obj) {
            if ((i10 & 8) != 0) {
                q5YIo = Q5YIo.CHAT;
            }
            companion.eszJ2B0a(activity, u080f, hicDZW, q5YIo, z10);
        }

        public final void eszJ2B0a(Activity activity, p672w2.U080F channel, com.paytm.android.chat.data.models.messages.HicDZW chatMessage, Q5YIo source, boolean z10) {
            Intrinsics.checkNotNullParameter(channel, "channel");
            Intrinsics.checkNotNullParameter(chatMessage, "chatMessage");
            Intrinsics.checkNotNullParameter(source, "source");
            APCSplitDetailActivity.fhDfH = channel;
            APCSplitDetailActivity.w8CBmK = chatMessage;
            com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5ZDWsfFRp = ((com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) chatMessage).zDWsfFRp();
            com.paytm.android.chat.data.models.messages.W7Cnq5.VVpVRy vVpVRy = w7Cnq5ZDWsfFRp instanceof com.paytm.android.chat.data.models.messages.W7Cnq5.VVpVRy ? (com.paytm.android.chat.data.models.messages.W7Cnq5.VVpVRy) w7Cnq5ZDWsfFRp : null;
            if (vVpVRy == null || activity == null) {
                return;
            }
            Intent intent = new Intent(activity, (Class<?>) APCSplitDetailActivity.class);
            intent.putExtra("chat_key_message_identifier", vVpVRy.zPJpxWz().toString());
            com.paytm.android.chat.data.models.messages.RkdvoZ rkdvoZZDWsfFRp = vVpVRy.zDWsfFRp();
            intent.putExtra("chat_key_split_name", rkdvoZZDWsfFRp != null ? rkdvoZZDWsfFRp.ivfTYNl() : null);
            com.paytm.android.chat.data.models.messages.RkdvoZ rkdvoZZDWsfFRp2 = vVpVRy.zDWsfFRp();
            intent.putExtra("chat_key_split_amount", rkdvoZZDWsfFRp2 != null ? rkdvoZZDWsfFRp2.eszJ2B0a() : null);
            intent.putExtra("chat_key_group_channel_url", channel.myMyVU());
            intent.putExtra("key_split_mode", TPlO3.VIA_CHAT_WINDOW_SPLIT_BUTTON);
            intent.putExtra("key_source", source);
            intent.putExtra("chat_key_is_new_channel", z10);
            intent.putExtra("split_flow", 1000);
            activity.startActivity(intent);
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements ChatRenameGroupBS.MY3jR {
        public final /* synthetic */ ChatRenameGroupBS aXYSYCVY;

        public N1vNRFSd(ChatRenameGroupBS chatRenameGroupBS) {
            this.aXYSYCVY = chatRenameGroupBS;
        }

        @Override // com.paytm.android.chat.bottomsheet.ChatRenameGroupBS.MY3jR
        public void eszJ2B0a(String str) {
            if (str != null && str.length() != 0) {
                APCSplitDetailActivity.this.xINpNt2d().jG8vLKI(str);
            }
            this.aXYSYCVY.aXYSYCVY();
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

    public static final void dJso1(APCSplitDetailActivity aPCSplitDetailActivity, View view) {
        aPCSplitDetailActivity.xINpNt2d().ahxwvx7();
    }

    public static final boolean fl0uGCpi(APCSplitDetailActivity aPCSplitDetailActivity) {
        return aPCSplitDetailActivity.isCreatorPresentInGroup && !aPCSplitDetailActivity.xINpNt2d().getIsCreatorDeactivated();
    }

    private final void gYrer6() {
        pShAnnp();
        sKXAQ1t();
        kZTVc();
    }

    private final void idA9qq() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), p310k3.MY3jR.aXYSYCVY(), null, new LNd998w(null), 2, null);
    }

    public static final void jMJwZ(APCSplitDetailActivity aPCSplitDetailActivity, View view) {
        aPCSplitDetailActivity.xINpNt2d().mtvoSHYx(true);
    }

    public static final void nQhc4EwB(APCSplitDetailActivity aPCSplitDetailActivity, View view) {
        aPCSplitDetailActivity.mOqPmzTu();
    }

    public static final void pnM8H(APCSplitDetailActivity aPCSplitDetailActivity, View view) {
        aPCSplitDetailActivity.onBackPressed();
    }

    public static final void uvpAZ(APCSplitDetailActivity aPCSplitDetailActivity, View view) {
        aPCSplitDetailActivity.xINpNt2d().mtvoSHYx(false);
    }

    public static final void v8p4FNN(APCSplitDetailActivity aPCSplitDetailActivity, int i10) {
        if (aPCSplitDetailActivity.xINpNt2d().getIsCreator()) {
            aPCSplitDetailActivity.xINpNt2d().xh7Miikf(i10);
        }
    }

    public static final void xcLzV(APCSplitDetailActivity aPCSplitDetailActivity, Y2.VI3TfJlk.W7Cnq5 payStateSplitDetail) {
        Intrinsics.checkNotNullParameter(payStateSplitDetail, "payStateSplitDetail");
        String strZPJpxWz = com.paytm.android.chat.utils.GU39Hcg.eszJ2B0a.zPJpxWz(aPCSplitDetailActivity.xINpNt2d().kYt7w());
        if (strZPJpxWz != null) {
            S2.MY3jR mY3jRX1WJE9FH = aPCSplitDetailActivity.x1WJE9FH();
            String strMyMyVU = aPCSplitDetailActivity.xINpNt2d().m8rcW6().myMyVU();
            String str = aPCSplitDetailActivity.messageId;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageId");
                str = null;
            }
            mY3jRX1WJE9FH.uTIfLNK0(strZPJpxWz, strMyMyVU, str);
        }
        aPCSplitDetailActivity.xINpNt2d().aJzbOa5L(payStateSplitDetail.aXYSYCVY());
    }

    @Override // com.paytm.android.chat.base.Lx1jI
    /* JADX INFO: renamed from: aYNvW, reason: merged with bridge method [inline-methods] */
    public ANdw3bYe ixFdeR() {
        jbJcSKo();
        String str = this.messageId;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageId");
            str = null;
        }
        return new ANdw3bYe(str, this.mode, this.source, fhDfH, this.channelUrl, this.deeplinkSource, xKNXp);
    }

    @Override // com.paytm.android.chat.base.APCBaseActivity
    /* JADX INFO: renamed from: b1ifR025, reason: merged with bridge method [inline-methods] */
    public M2.W7Cnq5 xDFeab8G() {
        return (M2.W7Cnq5) this.binding.getValue();
    }

    public final void cVesuPTl(boolean shouldShow) {
        if (Intrinsics.areEqual(getPackageName(), "com.example.paytmchat")) {
            Intent intent = new Intent(this, (Class<?>) PaytmChatMainActivity.class);
            intent.addFlags(67108864);
            intent.putExtra("showSnackBarIfChannelNA", shouldShow);
            startActivity(intent);
        } else {
            nimiGA().osx7Pl0E(this, "paytmmp://chat?featuretype=start_chat&showSnackBarIfChannelNA=" + shouldShow);
        }
        finish();
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity
    /* JADX INFO: renamed from: d2pAT, reason: merged with bridge method [inline-methods] */
    public VPCSplitDetailVM xINpNt2d() {
        return (VPCSplitDetailVM) this.viewModel.getValue();
    }

    @Override // com.paytm.android.chat.base.APCBaseActivity
    public void dUMDR3() {
        gYrer6();
        lCjgB6Qn();
        pLwVUFgf();
        if (this.splitDetailsFlow == 1001) {
            xINpNt2d().ytuWpJ();
        } else {
            xINpNt2d().mnnFu();
        }
        Toolbar toolbar = this.toolbar;
        if (toolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            toolbar = null;
        }
        toolbar.setTitle(getString(com.paytm.android.chat.LksRT6.chat_split_payment_detail));
        jac3rpKK(fc6oya3h.RFQ3AA8.eLbhX59K(this, com.paytm.android.chat.NUIvmoc.color_F5F9FE), true);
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

    public final com.paytm.android.chat.GU39Hcg jLPNJQ() {
        com.paytm.android.chat.GU39Hcg gU39Hcg = this.genericChatInteractionHelper;
        if (gU39Hcg != null) {
            return gU39Hcg;
        }
        Intrinsics.throwUninitializedPropertyAccessException("genericChatInteractionHelper");
        return null;
    }

    public final void jbJcSKo() {
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        SplitDataBean splitDataBeanOZ7qYn;
        SplitDataBean splitDataBeanOZ7qYn2;
        String str;
        com.paytm.android.chat.data.models.messages.Jg4Z0Io9 jg4Z0Io9 = xKNXp;
        if (jg4Z0Io9 == null || (str = jg4Z0Io9.messageId) == null || (stringExtra = str.toString()) == null) {
            Intent intent = getIntent();
            stringExtra = intent != null ? intent.getStringExtra("chat_key_message_identifier") : null;
            if (stringExtra == null) {
                throw new IllegalStateException("'chat_key_message_identifier' is required");
            }
        }
        this.messageId = stringExtra;
        com.paytm.android.chat.data.models.messages.Jg4Z0Io9 jg4Z0Io10 = xKNXp;
        if (jg4Z0Io10 == null || (splitDataBeanOZ7qYn2 = jg4Z0Io10.oZ7qYn()) == null || (stringExtra2 = splitDataBeanOZ7qYn2.getS_n()) == null) {
            Intent intent2 = getIntent();
            stringExtra2 = intent2 != null ? intent2.getStringExtra("chat_key_split_name") : null;
        }
        this.splitName = stringExtra2;
        com.paytm.android.chat.data.models.messages.Jg4Z0Io9 jg4Z0Io11 = xKNXp;
        if (jg4Z0Io11 == null || (splitDataBeanOZ7qYn = jg4Z0Io11.oZ7qYn()) == null || (stringExtra3 = splitDataBeanOZ7qYn.getDisplay_amount()) == null) {
            Intent intent3 = getIntent();
            stringExtra3 = intent3 != null ? intent3.getStringExtra("chat_key_split_amount") : null;
        }
        this.splitAmount = stringExtra3;
        Intent intent4 = getIntent();
        Serializable serializableExtra = intent4 != null ? intent4.getSerializableExtra("key_split_mode") : null;
        TPlO3 tPlO3 = serializableExtra instanceof TPlO3 ? (TPlO3) serializableExtra : null;
        if (tPlO3 == null) {
            throw new IllegalArgumentException("No Matching KEY_SPLIT_MODE Found");
        }
        this.mode = tPlO3;
        Intent intent5 = getIntent();
        Serializable serializableExtra2 = intent5 != null ? intent5.getSerializableExtra("key_source") : null;
        Q5YIo q5YIo = serializableExtra2 instanceof Q5YIo ? (Q5YIo) serializableExtra2 : null;
        if (q5YIo == null) {
            throw new IllegalArgumentException("No Matching KEY_SOURCE Found");
        }
        this.source = q5YIo;
        Intent intent6 = getIntent();
        if (intent6 == null) {
            throw new IllegalArgumentException("No Matching KEY chat_key_is_new_channel Found");
        }
        this.isNewChannel = intent6.getBooleanExtra("chat_key_is_new_channel", false);
        Intent intent7 = getIntent();
        this.channelUrl = intent7 != null ? intent7.getStringExtra("chat_key_group_channel_url") : null;
        Intent intent8 = getIntent();
        this.deeplinkSource = intent8 != null ? intent8.getStringExtra("chat_key_deeplink_source") : null;
        Intent intent9 = getIntent();
        this.splitDetailsFlow = intent9 != null ? intent9.getIntExtra("split_flow", 1001) : 1001;
    }

    public final void jm5yZfKh(boolean isSplitNoteEditable) {
        TextView textView = null;
        if (isSplitNoteEditable) {
            TextInputEditText textInputEditText = this.etSplitName;
            if (textInputEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSplitName");
                textInputEditText = null;
            }
            com.paytm.android.chat.Bv3FS.qLLw0g(textInputEditText);
            TextView textView2 = this.tvAddDesc;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvAddDesc");
            } else {
                textView = textView2;
            }
            com.paytm.android.chat.Bv3FS.nyeBEo(textView);
            return;
        }
        TextInputEditText textInputEditText2 = this.etSplitName;
        if (textInputEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSplitName");
            textInputEditText2 = null;
        }
        com.paytm.android.chat.Bv3FS.nyeBEo(textInputEditText2);
        TextView textView3 = this.tvAddDesc;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAddDesc");
        } else {
            textView = textView3;
        }
        com.paytm.android.chat.Bv3FS.qLLw0g(textView);
    }

    public final void jpIDt(String message, com.paytm.android.chat.utils.UjGBKKw variant) {
        Snackbar snackbar = this.snackbar;
        if (snackbar != null) {
            snackbar.eImdmIyv();
        }
        ConstraintLayout constraintLayout = this.parentLayout;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
            constraintLayout = null;
        }
        Snackbar snackbarAXYSYCVY = com.paytm.android.chat.utils.I1KGSb0S.aXYSYCVY(constraintLayout, this, message, variant, false, 0, 32, null);
        this.snackbar = snackbarAXYSYCVY;
        if (snackbarAXYSYCVY != null) {
            snackbarAXYSYCVY.kOOHmYh();
        }
    }

    public final void kZTVc() {
        FrameLayout frameLayout = (FrameLayout) findViewById(com.paytm.android.chat.JmXmcSi.flSplit);
        frameLayout.removeAllViews();
        LayoutInflater.from(frameLayout.getContext()).inflate(com.paytm.android.chat.Jg4Z0Io9.chat_members_payment_info, (ViewGroup) frameLayout, true);
        this.tvDetailsTotalNoOfMembers = (RoboTextView) frameLayout.findViewById(com.paytm.android.chat.JmXmcSi.tvDetailsTotalNoOfMembers);
        this.tvSelectAllMarkAsPaid = (RoboTextView) frameLayout.findViewById(com.paytm.android.chat.JmXmcSi.tvSelectAllMarkAsPaid);
        this.tvDeSelectAllMarkAsPaid = (RoboTextView) frameLayout.findViewById(com.paytm.android.chat.JmXmcSi.tvDeSelectAll);
        this.tvDetailsNoOfMembersPaid = (RoboTextView) frameLayout.findViewById(com.paytm.android.chat.JmXmcSi.tvDetailsNoOfMembersPaid);
        this.rvMembers = (RecyclerView) frameLayout.findViewById(com.paytm.android.chat.JmXmcSi.rvMembers);
        this.splitPaymentDetailsAdapter.mTWLV(new p186g2.U080F() { // from class: com.paytm.android.chat.activity.groups.GMtmhHQ
            @Override // p186g2.U080F
            public final void zDWsfFRp(int i10) {
                APCSplitDetailActivity.v8p4FNN(this.eszJ2B0a, i10);
            }
        });
        this.splitPaymentDetailsAdapter.rJCQt16(new p186g2.VI3TfJlk() { // from class: com.paytm.android.chat.activity.groups.ZKBAd
            @Override // p186g2.VI3TfJlk
            public final void eszJ2B0a(Y2.VI3TfJlk.W7Cnq5 w7Cnq5) {
                APCSplitDetailActivity.xcLzV(this.eszJ2B0a, w7Cnq5);
            }
        });
        xDFeab8G().dNE3s.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.chat.activity.groups.EY5bX
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                APCSplitDetailActivity.dJso1(this.njNibPNp, view);
            }
        });
        RoboTextView roboTextView = this.tvSelectAllMarkAsPaid;
        RoboTextView roboTextView2 = null;
        if (roboTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSelectAllMarkAsPaid");
            roboTextView = null;
        }
        roboTextView.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.chat.activity.groups.Qq2TyU2J
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                APCSplitDetailActivity.jMJwZ(this.njNibPNp, view);
            }
        });
        RoboTextView roboTextView3 = this.tvDeSelectAllMarkAsPaid;
        if (roboTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDeSelectAllMarkAsPaid");
        } else {
            roboTextView2 = roboTextView3;
        }
        roboTextView2.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.chat.activity.groups.AfGFIA
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                APCSplitDetailActivity.uvpAZ(this.njNibPNp, view);
            }
        });
    }

    public final void lCjgB6Qn() {
        RecyclerView recyclerView = this.rvMembers;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvMembers");
            recyclerView = null;
        }
        recyclerView.setAdapter(this.splitPaymentDetailsAdapter);
        RecyclerView recyclerView2 = this.rvMembers;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvMembers");
            recyclerView2 = null;
        }
        recyclerView2.setItemAnimator(null);
        this.splitPaymentDetailsAdapter.jAM6dcNA(new P2.AAnYcst() { // from class: com.paytm.android.chat.activity.groups.RNKsLmd
            @Override // P2.AAnYcst
            public final boolean eszJ2B0a() {
                return APCSplitDetailActivity.fl0uGCpi(this.eszJ2B0a);
            }
        });
    }

    public final void mOqPmzTu() {
        ChatRenameGroupBS chatRenameGroupBS = new ChatRenameGroupBS(new ContextThemeWrapper(this, Uc.AAnYcst.aXYSYCVY(false)));
        chatRenameGroupBS.setBottomSheetTitle(com.paytm.android.chat.Bv3FS.gA0EO(nimiGA().zDWsfFRp("chat_split_bs_title")));
        chatRenameGroupBS.setBottomSheetContent(com.paytm.android.chat.Bv3FS.gA0EO(nimiGA().zDWsfFRp("chat_split_bs_content")));
        String string = getString(com.paytm.android.chat.LksRT6.chat_split_bs_hint);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        chatRenameGroupBS.setHint(string);
        String string2 = getString(com.paytm.android.chat.LksRT6.chat_split_bs_cta_lbl);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        chatRenameGroupBS.setPrimaryBtnText(string2);
        chatRenameGroupBS.setClickListener(new N1vNRFSd(chatRenameGroupBS));
        chatRenameGroupBS.rjljd6i();
        qOG2riO().rjljd6i("split-detail-screen", R2.W7Cnq5.CHAT_EDIT_SPLIT_DESCRIPTION, new String[0]);
    }

    public final void oXeC8(String errorMsg) {
        if (errorMsg == null || StringsKt.isBlank(errorMsg)) {
            return;
        }
        jpIDt(errorMsg, com.paytm.android.chat.utils.UjGBKKw.ERROR);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        String str;
        if (xINpNt2d().getIsCreator() && xINpNt2d().getIsMarkAsPaidEnabled() && xINpNt2d().getSelectedMembersForMarkingAsPaid().size() != 0) {
            xINpNt2d().cS1hSU();
            return;
        }
        if (this.splitDetailsFlow == 1001) {
            if (xINpNt2d().getIsSplitDetailMessageFetchFromRemote()) {
                VPCSplitDetailVM vPCSplitDetailVMXINpNt2d = xINpNt2d();
                String str2 = this.messageId;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("messageId");
                    str2 = null;
                }
                Long longOrNull = StringsKt.toLongOrNull(str2);
                vPCSplitDetailVMXINpNt2d.aaT6EaG(longOrNull != null ? longOrNull.longValue() : 0L);
            }
            String str3 = this.channelUrl;
            if (str3 != null) {
                com.paytm.android.chat.GU39Hcg gU39HcgJLPNJQ = jLPNJQ();
                String str4 = this.messageId;
                if (str4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("messageId");
                    str = null;
                } else {
                    str = str4;
                }
                com.paytm.android.chat.GU39Hcg.egsKh(gU39HcgJLPNJQ, this, str3, str, false, new MPCChatSourceTracker("chatSplitDetailScreen", CJRCommonNetworkCall.VerticalId.CHAT, null, null, 12, null), "interface", false, 72, null);
            }
        }
        super.onBackPressed();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        getMenuInflater().inflate(com.paytm.android.chat.XR9Xco.chat_menu_groups_continue, menu);
        return true;
    }

    @Override // com.paytm.android.chat.base.APCBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        fhDfH = null;
        xKNXp = null;
        super.onDestroy();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        super.onOptionsItemSelected(item);
        int itemId = item.getItemId();
        if (itemId == 16908332) {
            onBackPressed();
            return true;
        }
        if (itemId != com.paytm.android.chat.JmXmcSi.action_share) {
            return true;
        }
        z8FYmQ();
        return true;
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        MenuItem menuItemFindItem = menu != null ? menu.findItem(com.paytm.android.chat.JmXmcSi.action_continue) : null;
        MenuItem menuItemFindItem2 = menu != null ? menu.findItem(com.paytm.android.chat.JmXmcSi.action_done) : null;
        this.menuItemDone = menuItemFindItem2;
        if (menuItemFindItem2 != null) {
            menuItemFindItem2.setVisible(false);
        }
        if (menuItemFindItem == null) {
            return true;
        }
        menuItemFindItem.setVisible(false);
        return true;
    }

    public final void pShAnnp() {
        Toolbar toolbar = (Toolbar) findViewById(com.paytm.android.chat.JmXmcSi.toolbar);
        this.toolbar = toolbar;
        if (toolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            toolbar = null;
        }
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.chat.activity.groups.UjGBKKw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                APCSplitDetailActivity.pnM8H(this.njNibPNp, view);
            }
        });
        setSupportActionBar(toolbar);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.gA0EO(true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00e1  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.paytm.android.chat.base.APCBaseActivity
    /* JADX INFO: renamed from: pWVfDNv, reason: merged with bridge method [inline-methods] */
    public void utI2b6(Y2.AliKj1I state) {
        Object next;
        String string;
        MenuItem menuItem;
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof Y2.AliKj1I.RFQ3AA8) {
            Button button = xDFeab8G().dNE3s;
            Intrinsics.checkNotNull(button);
            Y2.AliKj1I.RFQ3AA8 rfq3aa8 = (Y2.AliKj1I.RFQ3AA8) state;
            button.setVisibility(rfq3aa8.aXYSYCVY() ? 0 : 8);
            button.setEnabled(rfq3aa8.eszJ2B0a());
            button.setClickable(rfq3aa8.eszJ2B0a());
            Intrinsics.checkNotNull(button);
            return;
        }
        TextInputEditText textInputEditText = null;
        Toolbar toolbar = null;
        Toolbar toolbar2 = null;
        Toolbar toolbar3 = null;
        RoboTextView roboTextView = null;
        RoboTextView roboTextView2 = null;
        AmountInputLayout amountInputLayout = null;
        if (state instanceof Y2.AliKj1I.Bv3FS) {
            qfNLGfG();
            Y2.AliKj1I.Bv3FS bv3FS = (Y2.AliKj1I.Bv3FS) state;
            if (!bv3FS.aXYSYCVY().isEmpty()) {
                this.isCreatorPresentInGroup = xINpNt2d().o8XBpFs(bv3FS.aXYSYCVY());
                this.splitPaymentDetailsAdapter.submitList(bv3FS.aXYSYCVY());
                RoboTextView roboTextView3 = this.tvDetailsNoOfMembersPaid;
                if (roboTextView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvDetailsNoOfMembersPaid");
                    roboTextView3 = null;
                }
                roboTextView3.setText(getString(com.paytm.android.chat.LksRT6.chat_yet_to_pay, Integer.valueOf(xINpNt2d().rJZoEBN())));
                RoboTextView roboTextView4 = this.tvDetailsTotalNoOfMembers;
                if (roboTextView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvDetailsTotalNoOfMembers");
                    roboTextView4 = null;
                }
                roboTextView4.setText(getString(com.paytm.android.chat.LksRT6.chat_total_number_of_members, Integer.valueOf(bv3FS.aXYSYCVY().size())));
                Iterator it2 = bv3FS.aXYSYCVY().iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!((B2.XbU7b) next).oyaOvpOs());
                B2.XbU7b xbU7b = (B2.XbU7b) next;
                if (xbU7b == null) {
                    string = "Member";
                } else {
                    string = xbU7b.eTQUrp() ? getString(com.paytm.android.chat.LksRT6.chat_you) : xbU7b.qLLw0g();
                    if (string == null) {
                        string = "Member";
                    }
                }
                TextView textView = this.tvYouPaidTitle;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvYouPaidTitle");
                    textView = null;
                }
                textView.setText(getString(com.paytm.android.chat.LksRT6.chat_member_paid, string));
                ImageView imageView = this.ivGreenTick;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivGreenTick");
                    imageView = null;
                }
                imageView.setVisibility((xbU7b != null && xbU7b.eTQUrp()) == true ? 0 : 8);
                if (this.isCreatorPresentInGroup) {
                    int splitDetail = this.shareSplitFilter.getSplitDetail();
                    if (splitDetail == p217h2.FsJiNjAN.HIDE_FOR_ALL.getValue()) {
                        MenuItem menuItem2 = this.menuItemShare;
                        if (menuItem2 != null) {
                            menuItem2.setVisible(false);
                            Unit unit = Unit.INSTANCE;
                        }
                    } else if (splitDetail == p217h2.FsJiNjAN.SHOW_FOR_ALL.getValue()) {
                        MenuItem menuItem3 = this.menuItemShare;
                        if (menuItem3 != null) {
                            menuItem3.setVisible(true);
                            Unit unit2 = Unit.INSTANCE;
                        }
                    } else if (splitDetail == p217h2.FsJiNjAN.SHOW_FOR_CREATOR.getValue()) {
                        MenuItem menuItem4 = this.menuItemShare;
                        if (menuItem4 != null) {
                            menuItem4.setVisible(xbU7b != null && xbU7b.eTQUrp());
                            Unit unit3 = Unit.INSTANCE;
                        }
                    } else if (splitDetail == p217h2.FsJiNjAN.SHOW_FOR_NON_CREATORS.getValue() && (menuItem = this.menuItemShare) != null) {
                        menuItem.setVisible((xbU7b == null || xbU7b.eTQUrp()) ? false : true);
                        Unit unit4 = Unit.INSTANCE;
                    }
                } else {
                    MenuItem menuItem5 = this.menuItemShare;
                    if (menuItem5 != null) {
                        menuItem5.setVisible(false);
                        Unit unit5 = Unit.INSTANCE;
                    }
                }
            }
            xDFeab8G().dNE3s.setEnabled(bv3FS.eszJ2B0a() > 0);
            xDFeab8G().dNE3s.setClickable(bv3FS.eszJ2B0a() > 0);
            if (!xINpNt2d().getIsCreator()) {
                Toolbar toolbar4 = this.toolbar;
                if (toolbar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbar");
                } else {
                    toolbar3 = toolbar4;
                }
                toolbar3.setTitle(getString(com.paytm.android.chat.LksRT6.chat_split_payment_detail));
            } else if (bv3FS.eszJ2B0a() == 0) {
                Toolbar toolbar5 = this.toolbar;
                if (toolbar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbar");
                } else {
                    toolbar = toolbar5;
                }
                toolbar.setTitle(getString(com.paytm.android.chat.LksRT6.chat_split_payment_detail));
            } else {
                Toolbar toolbar6 = this.toolbar;
                if (toolbar6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbar");
                } else {
                    toolbar2 = toolbar6;
                }
                toolbar2.setTitle(getString(com.paytm.android.chat.LksRT6.chat_mark_as_paid_selected, Integer.valueOf(bv3FS.eszJ2B0a())));
            }
            qg4zObi();
            Unit unit6 = Unit.INSTANCE;
            return;
        }
        if (state instanceof Y2.AliKj1I.U080F) {
            RoboTextView roboTextView5 = this.tvSelectAllMarkAsPaid;
            if (roboTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSelectAllMarkAsPaid");
            } else {
                roboTextView = roboTextView5;
            }
            roboTextView.setVisibility(((Y2.AliKj1I.U080F) state).eszJ2B0a() ? 0 : 8);
            Unit unit7 = Unit.INSTANCE;
            return;
        }
        if (state instanceof Y2.AliKj1I.MY3jR) {
            RoboTextView roboTextView6 = this.tvDeSelectAllMarkAsPaid;
            if (roboTextView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvDeSelectAllMarkAsPaid");
            } else {
                roboTextView2 = roboTextView6;
            }
            roboTextView2.setVisibility(((Y2.AliKj1I.MY3jR) state).eszJ2B0a() ? 0 : 8);
            Unit unit8 = Unit.INSTANCE;
            return;
        }
        if (state instanceof Y2.AliKj1I.W7Cnq5) {
            qfNLGfG();
            Y2.AliKj1I.W7Cnq5 w7Cnq5 = (Y2.AliKj1I.W7Cnq5) state;
            jm5yZfKh(w7Cnq5.zDWsfFRp() && w7Cnq5.eLbhX59K());
            TextInputEditText textInputEditText2 = this.etSplitName;
            if (textInputEditText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSplitName");
                textInputEditText2 = null;
            }
            textInputEditText2.setVisibility((StringsKt.isBlank(w7Cnq5.eszJ2B0a()) || w7Cnq5.zDWsfFRp()) ? false : true ? 0 : 8);
            TextInputEditText textInputEditText3 = this.etSplitName;
            if (textInputEditText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSplitName");
                textInputEditText3 = null;
            }
            textInputEditText3.setEnabled(w7Cnq5.zDWsfFRp());
            TextInputEditText textInputEditText4 = this.etSplitName;
            if (textInputEditText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSplitName");
                textInputEditText4 = null;
            }
            textInputEditText4.setText(w7Cnq5.eszJ2B0a());
            if (w7Cnq5.eszJ2B0a().length() > 0) {
                TextInputEditText textInputEditText5 = this.etSplitName;
                if (textInputEditText5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etSplitName");
                    textInputEditText5 = null;
                }
                textInputEditText5.setHint("");
            }
            AmountInputLayout amountInputLayout2 = this.amountInputLayout;
            if (amountInputLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("amountInputLayout");
                amountInputLayout2 = null;
            }
            amountInputLayout2.setVisibility(StringsKt.isBlank(w7Cnq5.aXYSYCVY()) ? 8 : 0);
            AmountInputLayout amountInputLayout3 = this.amountInputLayout;
            if (amountInputLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("amountInputLayout");
            } else {
                amountInputLayout = amountInputLayout3;
            }
            amountInputLayout.setAmount(w7Cnq5.aXYSYCVY());
            qg4zObi();
            Unit unit9 = Unit.INSTANCE;
            return;
        }
        if (Intrinsics.areEqual(state, Y2.AliKj1I.LNd998w.eszJ2B0a)) {
            qg4zObi();
            Unit unit10 = Unit.INSTANCE;
            return;
        }
        if (state instanceof Y2.AliKj1I.GU39Hcg) {
            qfNLGfG();
            jpIDt(((Y2.AliKj1I.GU39Hcg) state).eszJ2B0a(), com.paytm.android.chat.utils.UjGBKKw.ERROR);
            Unit unit11 = Unit.INSTANCE;
            return;
        }
        if (state instanceof Y2.AliKj1I.HicDZW) {
            Y2.AliKj1I.HicDZW hicDZW = (Y2.AliKj1I.HicDZW) state;
            if (hicDZW.eszJ2B0a() != null) {
                jpIDt(hicDZW.eszJ2B0a(), com.paytm.android.chat.utils.UjGBKKw.ERROR);
                qOG2riO().rjljd6i("main-chat-screen", R2.W7Cnq5.PAY_CTA_CLICK_FAIL, qOG2riO().jAM6dcNA(xINpNt2d().m8rcW6(), null).getFirst(), this.source.getTitle(), "N/A", String.valueOf(gmzPK().yxejkub()), hicDZW.aXYSYCVY(), String.valueOf(xINpNt2d().m8rcW6().fIz14cTt()));
            }
            Unit unit12 = Unit.INSTANCE;
            return;
        }
        if (state instanceof Y2.AliKj1I.JQAVH) {
            Y2.AliKj1I.JQAVH jqavh = (Y2.AliKj1I.JQAVH) state;
            xINpNt2d().mbqfW(this, "SplitDetail", jqavh.aXYSYCVY(), jqavh.eszJ2B0a(), new MPCChatSourceTracker("splitDetailsScreen", CJRCommonNetworkCall.VerticalId.CHAT, null, null, 12, null));
            qOG2riO().rjljd6i("main-chat-screen", R2.W7Cnq5.PAY_CTA_CLICK_SUCCESS, qOG2riO().jAM6dcNA(xINpNt2d().m8rcW6(), null).getFirst(), jqavh.eszJ2B0a(), String.valueOf(this.isNewChannel), String.valueOf(gmzPK().yxejkub()), this.source.getTitle(), String.valueOf(xINpNt2d().m8rcW6().fIz14cTt()));
            Unit unit13 = Unit.INSTANCE;
            return;
        }
        if (Intrinsics.areEqual(state, Y2.AliKj1I.Lx1jI.eszJ2B0a)) {
            nimiGA().showSessionTimeOutAlert(this, null, null, new NetworkCustomError(), false, false);
            Unit unit14 = Unit.INSTANCE;
            return;
        }
        if (state instanceof Y2.AliKj1I.AAnYcst) {
            int i10 = AAnYcst.eszJ2B0a[((Y2.AliKj1I.AAnYcst) state).eszJ2B0a().ordinal()];
            if (i10 == 1) {
                MenuItem menuItem6 = this.menuItemDone;
                if (menuItem6 != null) {
                    menuItem6.setEnabled(true);
                    Unit unit15 = Unit.INSTANCE;
                }
                qfNLGfG();
                Unit unit16 = Unit.INSTANCE;
                return;
            }
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                qfNLGfG();
                Unit unit17 = Unit.INSTANCE;
                return;
            }
            MenuItem menuItem7 = this.menuItemDone;
            if (menuItem7 != null) {
                menuItem7.setEnabled(false);
                Unit unit18 = Unit.INSTANCE;
            }
            pLwVUFgf();
            Unit unit19 = Unit.INSTANCE;
            return;
        }
        if (state instanceof Y2.AliKj1I.Gyx10a) {
            qOG2riO().rjljd6i("split-detail-screen", R2.W7Cnq5.MARK_AS_PAID_CLICKED, String.valueOf(((Y2.AliKj1I.Gyx10a) state).eszJ2B0a()));
            Unit unit20 = Unit.INSTANCE;
            return;
        }
        if (state instanceof Y2.AliKj1I.NUIvmoc) {
            qOG2riO().rjljd6i("split-detail-screen", R2.W7Cnq5.SELECT, String.valueOf(((Y2.AliKj1I.NUIvmoc) state).eszJ2B0a()), getString(com.paytm.android.chat.LksRT6.chat_select_label));
            Unit unit21 = Unit.INSTANCE;
            return;
        }
        if (state instanceof Y2.AliKj1I.O5Z56VT6) {
            qOG2riO().rjljd6i("split-detail-screen", R2.W7Cnq5.SELECT, String.valueOf(((Y2.AliKj1I.O5Z56VT6) state).eszJ2B0a()));
            Unit unit22 = Unit.INSTANCE;
            return;
        }
        if (state instanceof Y2.AliKj1I.VI3TfJlk) {
            qOG2riO().rjljd6i("split-detail-screen", R2.W7Cnq5.SELECT, "0", getString(com.paytm.android.chat.LksRT6.chat_deselect_label));
            Unit unit23 = Unit.INSTANCE;
            return;
        }
        if (state instanceof Y2.AliKj1I.AXWzg4r) {
            oXeC8(((Y2.AliKj1I.AXWzg4r) state).eszJ2B0a());
            Unit unit24 = Unit.INSTANCE;
            return;
        }
        if (state instanceof Y2.AliKj1I.XbU7b) {
            cVesuPTl(((Y2.AliKj1I.XbU7b) state).eszJ2B0a());
            Unit unit25 = Unit.INSTANCE;
            return;
        }
        if (state instanceof Y2.AliKj1I.N1vNRFSd) {
            com.paytm.android.chat.GU39Hcg.egsKh(jLPNJQ(), this, ((Y2.AliKj1I.N1vNRFSd) state).eszJ2B0a(), null, false, new MPCChatSourceTracker("chatSplitDetailScreen", CJRCommonNetworkCall.VerticalId.CHAT, null, null, 12, null), "interface", false, 76, null);
            finish();
            Unit unit26 = Unit.INSTANCE;
            return;
        }
        if (!(state instanceof Y2.AliKj1I.SFMiYa)) {
            if (!(state instanceof Y2.AliKj1I.VVpVRy)) {
                throw new NoWhenBranchMatchedException();
            }
            String string2 = getString(com.paytm.android.chat.LksRT6.chat_message_something_went_wrong);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            jpIDt(string2, com.paytm.android.chat.utils.UjGBKKw.ERROR);
            qOG2riO().rjljd6i("split-detail-screen", R2.W7Cnq5.CHAT_SPLIT_NAME_EDIT_API, "failure");
            Unit unit27 = Unit.INSTANCE;
            return;
        }
        TextInputEditText textInputEditText6 = this.etSplitName;
        if (textInputEditText6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSplitName");
            textInputEditText6 = null;
        }
        com.paytm.android.chat.Bv3FS.nyeBEo(textInputEditText6);
        TextView textView2 = this.tvAddDesc;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAddDesc");
            textView2 = null;
        }
        com.paytm.android.chat.Bv3FS.qLLw0g(textView2);
        TextInputEditText textInputEditText7 = this.etSplitName;
        if (textInputEditText7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSplitName");
            textInputEditText7 = null;
        }
        textInputEditText7.setText(((Y2.AliKj1I.SFMiYa) state).eszJ2B0a());
        TextInputEditText textInputEditText8 = this.etSplitName;
        if (textInputEditText8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSplitName");
            textInputEditText8 = null;
        }
        textInputEditText8.setEnabled(false);
        TextInputEditText textInputEditText9 = this.etSplitName;
        if (textInputEditText9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSplitName");
        } else {
            textInputEditText = textInputEditText9;
        }
        textInputEditText.setHint("");
        qOG2riO().rjljd6i("split-detail-screen", R2.W7Cnq5.CHAT_SPLIT_NAME_EDIT_API, "success");
        String string3 = getString(com.paytm.android.chat.LksRT6.chat_split_name_changed_success);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        jpIDt(string3, com.paytm.android.chat.utils.UjGBKKw.SUCCESS);
        Unit unit28 = Unit.INSTANCE;
    }

    public final R2.N1vNRFSd qOG2riO() {
        R2.N1vNRFSd n1vNRFSd = this.analyticsManager;
        if (n1vNRFSd != null) {
            return n1vNRFSd;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsManager");
        return null;
    }

    public final void qg4zObi() {
        if (xINpNt2d().rJZoEBN() == 0) {
            RoboTextView roboTextView = this.tvDetailsNoOfMembersPaid;
            RoboTextView roboTextView2 = null;
            if (roboTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvDetailsNoOfMembersPaid");
                roboTextView = null;
            }
            com.paytm.android.chat.Bv3FS.qLLw0g(roboTextView);
            RoboTextView roboTextView3 = this.tvSelectAllMarkAsPaid;
            if (roboTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvSelectAllMarkAsPaid");
            } else {
                roboTextView2 = roboTextView3;
            }
            roboTextView2.setVisibility(8);
        }
        invalidateOptionsMenu();
    }

    public final void sKXAQ1t() {
        this.appBarLayout = (AppBarLayout) findViewById(com.paytm.android.chat.JmXmcSi.appBarLayout);
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) findViewById(com.paytm.android.chat.JmXmcSi.collapsingToolbar);
        this.collapsingToolbar = collapsingToolbarLayout;
        TextView textView = null;
        if (collapsingToolbarLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collapsingToolbar");
            collapsingToolbarLayout = null;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(collapsingToolbarLayout.getContext());
        int i10 = com.paytm.android.chat.Jg4Z0Io9.chat_header_split_page;
        CollapsingToolbarLayout collapsingToolbarLayout2 = this.collapsingToolbar;
        if (collapsingToolbarLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collapsingToolbar");
            collapsingToolbarLayout2 = null;
        }
        View viewInflate = layoutInflaterFrom.inflate(i10, (ViewGroup) collapsingToolbarLayout2, false);
        CollapsingToolbarLayout collapsingToolbarLayout3 = this.collapsingToolbar;
        if (collapsingToolbarLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collapsingToolbar");
            collapsingToolbarLayout3 = null;
        }
        collapsingToolbarLayout3.removeAllViews();
        CollapsingToolbarLayout collapsingToolbarLayout4 = this.collapsingToolbar;
        if (collapsingToolbarLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collapsingToolbar");
            collapsingToolbarLayout4 = null;
        }
        collapsingToolbarLayout4.addView(viewInflate);
        AmountInputLayout amountInputLayout = (AmountInputLayout) viewInflate.findViewById(com.paytm.android.chat.JmXmcSi.etAmountSplit);
        Intrinsics.checkNotNull(amountInputLayout);
        com.paytm.android.chat.Bv3FS.uTIfLNK0(amountInputLayout);
        this.amountInputLayout = amountInputLayout;
        TextInputEditText textInputEditText = (TextInputEditText) viewInflate.findViewById(com.paytm.android.chat.JmXmcSi.etGroupNameSplit);
        Intrinsics.checkNotNull(textInputEditText);
        com.paytm.android.chat.Bv3FS.uTIfLNK0(textInputEditText);
        this.etSplitName = textInputEditText;
        this.tvAddDesc = (TextView) viewInflate.findViewById(com.paytm.android.chat.JmXmcSi.addSplitDescBtn);
        this.ivGreenTick = (ImageView) viewInflate.findViewById(com.paytm.android.chat.JmXmcSi.ivGreenTick);
        this.parentLayout = (ConstraintLayout) findViewById(com.paytm.android.chat.JmXmcSi.parentLayout);
        TextView textView2 = (TextView) findViewById(com.paytm.android.chat.JmXmcSi.tvYouPaidTitle);
        this.tvYouPaidTitle = textView2;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvYouPaidTitle");
            textView2 = null;
        }
        textView2.setText((CharSequence) null);
        Toolbar toolbar = this.toolbar;
        if (toolbar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbar");
            toolbar = null;
        }
        setSupportActionBar(toolbar);
        AmountInputLayout amountInputLayout2 = this.amountInputLayout;
        if (amountInputLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("amountInputLayout");
            amountInputLayout2 = null;
        }
        String strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(this.splitAmount);
        if (strGA0EO == null) {
            strGA0EO = "0";
        }
        amountInputLayout2.setAmount(strGA0EO);
        AmountInputLayout amountInputLayout3 = this.amountInputLayout;
        if (amountInputLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("amountInputLayout");
            amountInputLayout3 = null;
        }
        amountInputLayout3.setTouchEnable(false);
        TextInputEditText textInputEditText2 = this.etSplitName;
        if (textInputEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSplitName");
            textInputEditText2 = null;
        }
        String str = this.splitName;
        if (str == null) {
            str = "";
        }
        textInputEditText2.setText(str);
        String str2 = this.splitName;
        if (str2 != null && str2.length() > 0) {
            TextInputEditText textInputEditText3 = this.etSplitName;
            if (textInputEditText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etSplitName");
                textInputEditText3 = null;
            }
            textInputEditText3.setHint("");
        }
        TextInputEditText textInputEditText4 = this.etSplitName;
        if (textInputEditText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSplitName");
            textInputEditText4 = null;
        }
        textInputEditText4.setInputType(524288);
        TextInputEditText textInputEditText5 = this.etSplitName;
        if (textInputEditText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSplitName");
            textInputEditText5 = null;
        }
        textInputEditText5.setFocusable(false);
        TextInputEditText textInputEditText6 = this.etSplitName;
        if (textInputEditText6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSplitName");
            textInputEditText6 = null;
        }
        textInputEditText6.setFocusableInTouchMode(false);
        TextInputEditText textInputEditText7 = this.etSplitName;
        if (textInputEditText7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etSplitName");
            textInputEditText7 = null;
        }
        textInputEditText7.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        TextView textView3 = this.tvAddDesc;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAddDesc");
        } else {
            textView = textView3;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.chat.activity.groups.I1KGSb0S
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                APCSplitDetailActivity.nQhc4EwB(this.njNibPNp, view);
            }
        });
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity
    public void sRtu3PUY() {
        N2.MY3jR.eszJ2B0a().rjljd6i(this);
        idA9qq();
        jbJcSKo();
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

    public final S2.MY3jR x1WJE9FH() {
        S2.MY3jR mY3jR = this.sessionManager;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sessionManager");
        return null;
    }

    public final void z8FYmQ() {
        if (com.paytm.android.chat.utils.JmXmcSi.eszJ2B0a()) {
            qOG2riO().rjljd6i("split-detail-screen", R2.W7Cnq5.SHARE, new String[0]);
            String str = this.channelUrl;
            String str2 = this.messageId;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageId");
                str2 = null;
            }
            if (str != null) {
                APCShareSplit.INSTANCE.eszJ2B0a(this, str2, str, "split-detail-screen");
            }
        }
    }
}
