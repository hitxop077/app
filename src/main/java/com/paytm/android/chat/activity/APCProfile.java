package com.paytm.android.chat.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.Toast;
import androidx.activity.ComponentActivity;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytm.android.chat.activity.groups.APCAddMembersActivity;
import com.paytm.android.chat.base.APCComposeBaseActivity;
import com.paytm.android.chat.bean.ChannelMetaData;
import com.paytm.android.chat.bean.ChatType;
import com.paytm.android.chat.bean.NamingBehaviour;
import com.paytm.android.chat.bottomsheet.ChatRenameGroupBS;
import com.paytm.android.chat.bottomsheet.ConfirmationBottomSheet;
import com.paytm.android.chat.ui.screen.NZ3tK;
import com.paytm.android.chat.view.AttachBottomSheet;
import com.paytm.android.chat.view.PayButtonView;
import com.paytm.android.chat.viewmodels.VPCProfile;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.paytm.auth.OAuthDataProviderImpl;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCPulseFlow;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000  \u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0002¡\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0006J\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0006J%\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0006J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u0006J\u000f\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\tH\u0002¢\u0006\u0004\b\"\u0010\u0006J\u0017\u0010%\u001a\u00020\t2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\t2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J#\u0010.\u001a\u00020\t2\b\b\u0001\u0010,\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020#H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\tH\u0002¢\u0006\u0004\b0\u0010\u0006J\u000f\u00101\u001a\u00020\tH\u0002¢\u0006\u0004\b1\u0010\u0006J\u000f\u00102\u001a\u00020\tH\u0002¢\u0006\u0004\b2\u0010\u0006J\u0017\u00105\u001a\u00020\t2\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\t2\u0006\u00107\u001a\u00020\u0007H\u0002¢\u0006\u0004\b8\u0010\u000bJ\u0017\u00109\u001a\u00020\t2\u0006\u00107\u001a\u00020\u0007H\u0002¢\u0006\u0004\b9\u0010\u000bJ\u0017\u0010:\u001a\u00020\t2\u0006\u00107\u001a\u00020\u0007H\u0002¢\u0006\u0004\b:\u0010\u000bJ\u001f\u0010=\u001a\u00020\t2\u0006\u0010;\u001a\u00020\u00072\u0006\u0010<\u001a\u00020\u0007H\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020\t2\u0006\u00107\u001a\u00020\u0007H\u0002¢\u0006\u0004\b?\u0010\u000bJ\u0017\u0010@\u001a\u00020\t2\u0006\u00107\u001a\u00020\u0007H\u0002¢\u0006\u0004\b@\u0010\u000bJ\u0017\u0010B\u001a\u00020\t2\u0006\u0010A\u001a\u00020#H\u0002¢\u0006\u0004\bB\u0010&J\u000f\u0010C\u001a\u00020\tH\u0002¢\u0006\u0004\bC\u0010\u0006J\u000f\u0010D\u001a\u00020#H\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\tH\u0015¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\tH\u0014¢\u0006\u0004\bH\u0010\u0006J\u000f\u0010I\u001a\u00020\tH\u0014¢\u0006\u0004\bI\u0010\u0006J\u000f\u0010J\u001a\u00020\tH\u0014¢\u0006\u0004\bJ\u0010\u0006J\u0019\u0010L\u001a\u00020\t2\b\u0010K\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\bL\u0010\u000bJ\u000f\u0010M\u001a\u00020\tH\u0016¢\u0006\u0004\bM\u0010\u0006R\u001b\u0010R\u001a\u00020\u00028TX\u0094\u0084\u0002¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\"\u0010Z\u001a\u00020S8\u0010@\u0010X\u0091.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010b\u001a\u00020[8\u0010@\u0010X\u0091.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010j\u001a\u00020c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\"\u0010r\u001a\u00020k8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\"\u0010z\u001a\u00020s8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR\u001d\u0010\u007f\u001a\u0004\u0018\u00010{8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b|\u0010O\u001a\u0004\b}\u0010~R \u0010\u0082\u0001\u001a\u0004\u0018\u00010\u00078BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010O\u001a\u0005\b\u0081\u0001\u0010\u001eR\u001a\u0010\u0086\u0001\u001a\u00030\u0083\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R&\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130\u0087\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0088\u0001\u0010O\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001c\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001a\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bJ\u0010\u0090\u0001R\u001b\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0090\u0001R\u001c\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0094\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001c\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0094\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0096\u0001R\u001c\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u0094\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u0096\u0001R\u001b\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u0094\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bH\u0010\u0096\u0001R\u001b\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001¨\u0006¢\u0001"}, d2 = {"Lcom/paytm/android/chat/activity/APCProfile;", "Lcom/paytm/android/chat/base/APCComposeBaseActivity;", "Lcom/paytm/android/chat/viewmodels/VPCProfile;", "LY2/O5Z56VT6;", "Lcom/paytm/android/chat/view/AttachBottomSheet$MY3jR;", "<init>", "()V", "", "deepLink", "", "ngYtJ1cC", "(Ljava/lang/String;)V", "idA9qq", "channelUrl", "oXxpXY", "yfybksym", "LY2/SFMiYa;", PaytmDbTables$ContactLogColumns.USER, "", "Lf2/RFQ3AA8$MY3jR;", "listOfDataHolder", "k1LND7E1", "(LY2/SFMiYa;Ljava/util/List;)V", "mOqPmzTu", "LY2/VI3TfJlk$N1vNRFSd;", "profilePayButtonState", "mEx3H", "(LY2/VI3TfJlk$N1vNRFSd;)V", "fNlKEW8", "rezJjFJo", "()Ljava/lang/String;", "Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;", "hbAvDA5", "()Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;", "catQJwg", "", OAuthDataProviderImpl.IS_DARK_MODE, "lF33E", "(Z)V", "Lcom/paytm/android/chat/usecase/groups/NUIvmoc;", "inviteData", "dxmdhl6", "(Lcom/paytm/android/chat/usecase/groups/NUIvmoc;)V", "", "colorRes", "isLight", "wPmIc", "(IZ)V", "ut8kMkOs", "ncaY0ovd", "rnrPz2FW", "Lw2/U080F;", "channel", "y2LsG", "(Lw2/U080F;)V", "ctaTitle", "tGEOvI2", "nZA6mbkU", "eYV4OT", "ctaText", "confirmationCTAText", "oXeC8", "(Ljava/lang/String;Ljava/lang/String;)V", "z8FYmQ", "jpIDt", "existing", "pWVfDNv", "loUCr", "jjhZYMmG", "()Z", "tEbMphw", "(Landroidx/compose/runtime/SFMiYa;I)V", "nhkrxQ", "init", "sRtu3PUY", "position", "ajI4U", "onBackPressed", "xINpNt2d", "Lkotlin/Lazy;", "a3NdtE", "()Lcom/paytm/android/chat/viewmodels/VPCProfile;", "viewModel", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "fdmP9GD", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "gmzPK", "()Lcom/paytm/android/chat/managers/syncing/MY3jR;", "setSyncManager$imsdk_release", "(Lcom/paytm/android/chat/managers/syncing/MY3jR;)V", "syncManager", "Lcom/paytm/android/chat/contact/GU39Hcg;", "vskcqLTQ", "Lcom/paytm/android/chat/contact/GU39Hcg;", "vo5p9AUA", "()Lcom/paytm/android/chat/contact/GU39Hcg;", "setContactsManager$imsdk_release", "(Lcom/paytm/android/chat/contact/GU39Hcg;)V", "contactsManager", "LR2/N1vNRFSd;", "pz7TsV", "LR2/N1vNRFSd;", "jm5yZfKh", "()LR2/N1vNRFSd;", "setAnalyticsManager", "(LR2/N1vNRFSd;)V", "analyticsManager", "Lcom/paytm/android/chat/GU39Hcg;", "dNE3s", "Lcom/paytm/android/chat/GU39Hcg;", "bHQIPFRl", "()Lcom/paytm/android/chat/GU39Hcg;", "setGenericChatInteractionHelper", "(Lcom/paytm/android/chat/GU39Hcg;)V", "genericChatInteractionHelper", "Le3/LNd998w;", "i2VlO", "Le3/LNd998w;", "qH1ZRC", "()Le3/LNd998w;", "setUtilityUseCase", "(Le3/LNd998w;)V", "utilityUseCase", "Lh2/MY3jR;", "zigsCJW", "ymaVJO", "()Lh2/MY3jR;", "launchParams", "ca3iT", "h8vFiYqL", "source", "Lcom/paytm/android/chat/view/AttachBottomSheet;", "bBHqyf", "Lcom/paytm/android/chat/view/AttachBottomSheet;", "mAttachBottomSheet", "", "xnFvJEz", "qg4zObi", "()Ljava/util/List;", "bottomSheetList", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;", "cOkM2", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;", "currentUserAttachedToBS", "Ljava/lang/String;", "currentlyClickedUserSendBirdId", "ytgMq", "currentlyClickedGroupMemberName", "Lcom/paytm/android/chat/bottomsheet/ConfirmationBottomSheet;", "lw3QOa", "Lcom/paytm/android/chat/bottomsheet/ConfirmationBottomSheet;", "leaveAndDeleteConfirmationDialog", "qLTwSRg", "dismissAsAdminConfirmationDialog", "kEFka3", "removeUserConfirmationDialog", "makeAdminConfirmationDialog", "gzG2nSGx", "LY2/SFMiYa;", "selectGroupMemberUIData", "aunfN", "MY3jR", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class APCProfile extends APCComposeBaseActivity<VPCProfile, Y2.O5Z56VT6> implements AttachBottomSheet.MY3jR {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int lxTJQA = 8;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public AttachBottomSheet mAttachBottomSheet;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public ChatPayeeUser currentUserAttachedToBS;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public com.paytm.android.chat.GU39Hcg genericChatInteractionHelper;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public com.paytm.android.chat.managers.syncing.MY3jR syncManager;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public Y2.SFMiYa selectGroupMemberUIData;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public p126e3.LNd998w utilityUseCase;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public ConfirmationBottomSheet removeUserConfirmationDialog;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public ConfirmationBottomSheet leaveAndDeleteConfirmationDialog;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public ConfirmationBottomSheet makeAdminConfirmationDialog;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public R2.N1vNRFSd analyticsManager;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public ConfirmationBottomSheet dismissAsAdminConfirmationDialog;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public String currentlyClickedUserSendBirdId;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public com.paytm.android.chat.contact.GU39Hcg contactsManager;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public String currentlyClickedGroupMemberName;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Lazy viewModel = new androidx.lifecycle.D4KLUvX(Reflection.getOrCreateKotlinClass(VPCProfile.class), new N1vNRFSd(this), new Function0() { // from class: com.paytm.android.chat.activity.Ctz0A
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return APCProfile.rVUZ0kT(this.njNibPNp);
        }
    }, new XbU7b(null, this));

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final Lazy launchParams = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.activity.DrXCNOo9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return APCProfile.ekiPo(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final Lazy source = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.activity.B7egvu
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return APCProfile.bPMWP(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final Lazy bottomSheetList = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.activity.Db8eU7XV
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return APCProfile.aYNvW();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[PayButtonView.Type.values().length];
            try {
                iArr[PayButtonView.Type.PAY_BUTTON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PayButtonView.Type.EBD_BUTTON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PayButtonView.Type.SELF_TRANSFER_BUTTON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[NamingBehaviour.values().length];
            try {
                iArr2[NamingBehaviour.TEMPLATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            aXYSYCVY = iArr2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements ChatRenameGroupBS.MY3jR {
        public final /* synthetic */ ChatRenameGroupBS aXYSYCVY;

        public LNd998w(ChatRenameGroupBS chatRenameGroupBS) {
            this.aXYSYCVY = chatRenameGroupBS;
        }

        @Override // com.paytm.android.chat.bottomsheet.ChatRenameGroupBS.MY3jR
        public void eszJ2B0a(String str) {
            APCProfile.this.jm5yZfKh().rjljd6i("group-profile-screen", R2.W7Cnq5.GROUP_NAME_CHANGE, new String[0]);
            if (str == null || StringsKt.isBlank(str)) {
                this.aXYSYCVY.aXYSYCVY();
                APCProfile.this.a3NdtE().nuVNgEgU(APCProfile.this.qH1ZRC().getString(com.paytm.android.chat.LksRT6.chat_enter_group_name), com.paytm.android.chat.utils.UjGBKKw.ERROR);
            } else {
                this.aXYSYCVY.aXYSYCVY();
                APCProfile.this.a3NdtE().ywA25jds(str);
            }
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.chat.activity.APCProfile$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY(Context context, String channelUrl, p217h2.MY3jR launchParams, String source) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
            Intrinsics.checkNotNullParameter(launchParams, "launchParams");
            Intrinsics.checkNotNullParameter(source, "source");
            Intent intent = new Intent(context, (Class<?>) APCProfile.class);
            com.paytm.android.chat.utils.PGzD6265.eszJ2B0a(intent, context);
            intent.putExtra("channelUrl", channelUrl);
            intent.putExtra("launchParams", launchParams);
            intent.putExtra("source", source);
            context.startActivity(intent);
        }

        public final void eLbhX59K(Activity activity, String str, int i10, String joinDate, p217h2.MY3jR mY3jR, String source) {
            Intrinsics.checkNotNullParameter(joinDate, "joinDate");
            Intrinsics.checkNotNullParameter(source, "source");
            if (activity == null || str == null) {
                return;
            }
            Intent intent = new Intent(activity, (Class<?>) APCProfile.class);
            intent.putExtra("channelUrl", str);
            intent.putExtra("dateJoin", joinDate);
            intent.putExtra("launchParams", mY3jR);
            intent.putExtra("source", source);
            activity.startActivityForResult(intent, i10);
        }

        public final void eszJ2B0a(Context context, p217h2.MY3jR launchParams, String source) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(launchParams, "launchParams");
            Intrinsics.checkNotNullParameter(source, "source");
            Intent intent = new Intent(context, (Class<?>) APCProfile.class);
            com.paytm.android.chat.utils.PGzD6265.eszJ2B0a(intent, context);
            intent.putExtra("launchParams", launchParams);
            intent.putExtra("source", source);
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function0 {
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final androidx.lifecycle.PNhZ1c invoke() {
            return this.$this_viewModels.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ APCProfile this$0;

            /* JADX INFO: renamed from: com.paytm.android.chat.activity.APCProfile$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0911MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ APCProfile njNibPNp;
                public final /* synthetic */ kotlinx.coroutines.QLaNltKD vo5p9AUA;

                public C0911MY3jR(APCProfile aPCProfile, kotlinx.coroutines.QLaNltKD qLaNltKD) {
                    this.njNibPNp = aPCProfile;
                    this.vo5p9AUA = qLaNltKD;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(VPCProfile.AAnYcst aAnYcst, Continuation continuation) {
                    MPCChatSourceTracker source;
                    Object objM429constructorimpl;
                    if (Intrinsics.areEqual(aAnYcst, VPCProfile.AAnYcst.N1vNRFSd.eszJ2B0a)) {
                        this.njNibPNp.finish();
                    } else if (Intrinsics.areEqual(aAnYcst, VPCProfile.AAnYcst.LNd998w.eszJ2B0a)) {
                        this.njNibPNp.a3NdtE().jG8vLKI(this.njNibPNp);
                    } else {
                        Map<String, String> extraInfo = null;
                        if (aAnYcst instanceof VPCProfile.AAnYcst.MY3jR) {
                            this.njNibPNp.startActivity(p218h3.MY3jR.aXYSYCVY(null, ((VPCProfile.AAnYcst.MY3jR) aAnYcst).eszJ2B0a(), true, 1, null));
                            this.njNibPNp.pWVfDNv(true);
                        } else if (aAnYcst instanceof VPCProfile.AAnYcst.C1059AAnYcst) {
                            APCProfile aPCProfile = this.njNibPNp;
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                aPCProfile.startActivity(p218h3.MY3jR.aXYSYCVY(((VPCProfile.AAnYcst.C1059AAnYcst) aAnYcst).eszJ2B0a(), ((VPCProfile.AAnYcst.C1059AAnYcst) aAnYcst).aXYSYCVY(), false, 4, null));
                                aPCProfile.pWVfDNv(false);
                                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th2) {
                                Result.Companion companion2 = Result.INSTANCE;
                                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                            }
                            APCProfile aPCProfile2 = this.njNibPNp;
                            if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
                                VPCProfile vPCProfileA3NdtE = aPCProfile2.a3NdtE();
                                String string = aPCProfile2.getString(com.paytm.android.chat.LksRT6.chat_message_something_went_wrong);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                vPCProfileA3NdtE.nuVNgEgU(string, com.paytm.android.chat.utils.UjGBKKw.ERROR);
                            }
                            Result.m428boximpl(objM429constructorimpl);
                        } else if (Intrinsics.areEqual(aAnYcst, VPCProfile.AAnYcst.VVpVRy.eszJ2B0a)) {
                            this.njNibPNp.nimiGA().showSessionTimeOutAlert(this.njNibPNp, null, null, new NetworkCustomError(), false, false);
                        } else if (aAnYcst instanceof VPCProfile.AAnYcst.JQAVH) {
                            VPCProfile.AAnYcst.JQAVH jqavh = (VPCProfile.AAnYcst.JQAVH) aAnYcst;
                            this.njNibPNp.a3NdtE().gQqCm(this.njNibPNp, jqavh.eszJ2B0a(), jqavh.aXYSYCVY(), this.njNibPNp.hbAvDA5());
                        } else if (aAnYcst instanceof VPCProfile.AAnYcst.Lx1jI) {
                            VPCProfile vPCProfileA3NdtE2 = this.njNibPNp.a3NdtE();
                            APCProfile aPCProfile3 = this.njNibPNp;
                            p672w2.U080F u080fEszJ2B0a = ((VPCProfile.AAnYcst.Lx1jI) aAnYcst).eszJ2B0a();
                            p217h2.MY3jR mY3jRYmaVJO = this.njNibPNp.ymaVJO();
                            String refId = mY3jRYmaVJO != null ? mY3jRYmaVJO.getRefId() : null;
                            p217h2.MY3jR mY3jRYmaVJO2 = this.njNibPNp.ymaVJO();
                            if (mY3jRYmaVJO2 != null && (source = mY3jRYmaVJO2.getSource()) != null) {
                                extraInfo = source.getExtraInfo();
                            }
                            vPCProfileA3NdtE2.f65E22u(aPCProfile3, u080fEszJ2B0a, refId, "Preload", extraInfo);
                        } else if (Intrinsics.areEqual(aAnYcst, VPCProfile.AAnYcst.RFQ3AA8.eszJ2B0a)) {
                            p672w2.U080F u080fPOWyalWZ = this.njNibPNp.a3NdtE().getChannel();
                            if (u080fPOWyalWZ == null) {
                                throw new IllegalArgumentException("Can't edit group name channel is null");
                            }
                            this.njNibPNp.y2LsG(u080fPOWyalWZ);
                        } else if (Intrinsics.areEqual(aAnYcst, VPCProfile.AAnYcst.GU39Hcg.eszJ2B0a)) {
                            this.njNibPNp.ut8kMkOs();
                        } else if (Intrinsics.areEqual(aAnYcst, VPCProfile.AAnYcst.Bv3FS.eszJ2B0a)) {
                            APCProfile aPCProfile4 = this.njNibPNp;
                            Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
                            Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
                            aPCProfile4.lF33E(boolAkPTh9t.booleanValue());
                        } else if (aAnYcst instanceof VPCProfile.AAnYcst.SFMiYa) {
                            VPCProfile.AAnYcst.SFMiYa sFMiYa = (VPCProfile.AAnYcst.SFMiYa) aAnYcst;
                            this.njNibPNp.wPmIc(sFMiYa.eszJ2B0a(), sFMiYa.aXYSYCVY());
                        } else if (aAnYcst instanceof VPCProfile.AAnYcst.XbU7b) {
                            this.njNibPNp.nimiGA().osx7Pl0E(this.njNibPNp, ((VPCProfile.AAnYcst.XbU7b) aAnYcst).eszJ2B0a());
                        } else if (Intrinsics.areEqual(aAnYcst, VPCProfile.AAnYcst.VI3TfJlk.eszJ2B0a)) {
                            this.njNibPNp.ncaY0ovd();
                        } else if (Intrinsics.areEqual(aAnYcst, VPCProfile.AAnYcst.HicDZW.eszJ2B0a)) {
                            this.njNibPNp.rnrPz2FW();
                        } else if (aAnYcst instanceof VPCProfile.AAnYcst.W7Cnq5) {
                            VPCProfile.AAnYcst.W7Cnq5 w7Cnq5 = (VPCProfile.AAnYcst.W7Cnq5) aAnYcst;
                            this.njNibPNp.k1LND7E1(w7Cnq5.eszJ2B0a(), w7Cnq5.aXYSYCVY());
                        } else if (aAnYcst instanceof VPCProfile.AAnYcst.U080F) {
                            this.njNibPNp.dxmdhl6(((VPCProfile.AAnYcst.U080F) aAnYcst).eszJ2B0a());
                        } else {
                            if (!(aAnYcst instanceof VPCProfile.AAnYcst.Gyx10a)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            com.paytm.android.chat.utils.UvR31Td.eLbhX59K(this.njNibPNp.qH1ZRC().getString(((VPCProfile.AAnYcst.Gyx10a) aAnYcst).eszJ2B0a()));
                        }
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(APCProfile aPCProfile, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = aPCProfile;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                    kotlinx.coroutines.flow.Qq2TyU2J qq2TyU2JM9CVKvQy = this.this$0.a3NdtE().getEvent();
                    C0911MY3jR c0911MY3jR = new C0911MY3jR(this.this$0, qLaNltKD);
                    this.label = 1;
                    if (qq2TyU2JM9CVKvQy.collect(c0911MY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return APCProfile.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                APCProfile aPCProfile = APCProfile.this;
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(aPCProfile, null);
                this.label = 1;
                if (androidx.lifecycle.YcaGN.aXYSYCVY(aPCProfile, aAnYcst, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function0 {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(Function0 function0, ComponentActivity componentActivity) {
            super(0);
            this.$extrasProducer = function0;
            this.$this_viewModels = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final giothpj5.MY3jR invoke() {
            giothpj5.MY3jR mY3jR;
            Function0 function0 = this.$extrasProducer;
            return (function0 == null || (mY3jR = (giothpj5.MY3jR) function0.invoke()) == null) ? this.$this_viewModels.getDefaultViewModelCreationExtras() : mY3jR;
        }
    }

    public static final List aYNvW() {
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        arrayList.add(new f2.RFQ3AA8.MY3jR("View Profile", com.paytm.android.chat.AXWzg4r.chat_ic_user, "View Profile", com.paytm.android.chat.LksRT6.chat_module_view_profile, 0, i10, false, 112, null));
        byte b10 = 0 == true ? 1 : 0;
        arrayList.add(new f2.RFQ3AA8.MY3jR("Chat", com.paytm.android.chat.AXWzg4r.chat_ic_chat, "Chat", com.paytm.android.chat.LksRT6.chat_module_chat, i10, b10, false, 112, null));
        return arrayList;
    }

    public static final void awwDYus(APCProfile aPCProfile, Y2.SFMiYa sFMiYa, String str, String str2, View view) {
        aPCProfile.a3NdtE().ahGz5t(sFMiYa);
        aPCProfile.oXeC8(str, str2);
        ConfirmationBottomSheet confirmationBottomSheet = aPCProfile.makeAdminConfirmationDialog;
        if (confirmationBottomSheet != null) {
            confirmationBottomSheet.aXYSYCVY();
        }
    }

    public static final String bPMWP(APCProfile aPCProfile) {
        Intent intent = aPCProfile.getIntent();
        if (intent != null) {
            return intent.getStringExtra("source");
        }
        return null;
    }

    public static final void cHqesYC(APCProfile aPCProfile, String str, String str2, View view) {
        aPCProfile.oXeC8(str, str2);
        ConfirmationBottomSheet confirmationBottomSheet = aPCProfile.removeUserConfirmationDialog;
        if (confirmationBottomSheet != null) {
            confirmationBottomSheet.aXYSYCVY();
        }
    }

    public static final Unit d2pAT(APCProfile aPCProfile, String content, String title) {
        String strFIz14cTt;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(title, "title");
        R2.N1vNRFSd n1vNRFSdJm5yZfKh = aPCProfile.jm5yZfKh();
        R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.CHAT_COPY_FEATURE;
        p672w2.U080F u080fPOWyalWZ = aPCProfile.a3NdtE().getChannel();
        if (u080fPOWyalWZ == null || (strFIz14cTt = u080fPOWyalWZ.fIz14cTt()) == null) {
            strFIz14cTt = "N/A";
        }
        n1vNRFSdJm5yZfKh.rjljd6i("chat-profile-screen", w7Cnq5, strFIz14cTt, title);
        com.paytm.android.chat.utils.QChIE25g.eszJ2B0a(aPCProfile, content);
        aPCProfile.a3NdtE().nuVNgEgU(aPCProfile.qH1ZRC().q1ORKN(com.paytm.android.chat.LksRT6.chat_title_copied_to_clipboard, title), com.paytm.android.chat.utils.UjGBKKw.SUCCESS);
        return Unit.INSTANCE;
    }

    public static final void eKMa02P(APCProfile aPCProfile, String str, String str2, View view) {
        aPCProfile.oXeC8(str, str2);
        ConfirmationBottomSheet confirmationBottomSheet = aPCProfile.leaveAndDeleteConfirmationDialog;
        if (confirmationBottomSheet != null) {
            confirmationBottomSheet.aXYSYCVY();
        }
    }

    public static final p217h2.MY3jR ekiPo(APCProfile aPCProfile) {
        Intent intent = aPCProfile.getIntent();
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra("launchParams") : null;
        if (serializableExtra instanceof p217h2.MY3jR) {
            return (p217h2.MY3jR) serializableExtra;
        }
        return null;
    }

    private final String h8vFiYqL() {
        return (String) this.source.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MPCChatSourceTracker hbAvDA5() {
        String dlSource;
        MPCChatSourceTracker source;
        String strRezJjFJo = rezJjFJo();
        p217h2.MY3jR mY3jRYmaVJO = ymaVJO();
        if (mY3jRYmaVJO != null && (source = mY3jRYmaVJO.getSource()) != null) {
            Map mutableMap = MapsKt.toMutableMap(source.getAnLabels());
            mutableMap.put("event_category", strRezJjFJo);
            Unit unit = Unit.INSTANCE;
            MPCChatSourceTracker mPCChatSourceTrackerCopy$default = MPCChatSourceTracker.copy$default(source, null, null, mutableMap, null, 11, null);
            if (mPCChatSourceTrackerCopy$default != null) {
                return mPCChatSourceTrackerCopy$default;
            }
        }
        p217h2.MY3jR mY3jRYmaVJO2 = ymaVJO();
        if (mY3jRYmaVJO2 == null || (dlSource = mY3jRYmaVJO2.getDlSource()) == null) {
            dlSource = "chatProfileScreen";
        }
        return new MPCChatSourceTracker(dlSource, CJRCommonNetworkCall.VerticalId.CHAT, MapsKt.mapOf(TuplesKt.to("event_category", strRezJjFJo)), null, 8, null);
    }

    public static final Unit jLPNJQ(APCProfile aPCProfile) {
        aPCProfile.idA9qq();
        return Unit.INSTANCE;
    }

    public static final Unit jMJwZ(APCProfile aPCProfile) {
        aPCProfile.finish();
        return Unit.INSTANCE;
    }

    public static final Unit kZTVc(APCProfile aPCProfile, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        aPCProfile.tEbMphw(sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void kizXFy(APCProfile aPCProfile, String str, String str2, View view) {
        aPCProfile.a3NdtE().cC1u7();
        aPCProfile.oXeC8(str, str2);
        ConfirmationBottomSheet confirmationBottomSheet = aPCProfile.leaveAndDeleteConfirmationDialog;
        if (confirmationBottomSheet != null) {
            confirmationBottomSheet.aXYSYCVY();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void lF33E(boolean isDarkMode) {
        androidx.core.view.ZIAa4n.aXYSYCVY(getWindow(), getWindow().getDecorView()).ivfTYNl(!isDarkMode);
        int iZ3luKc = com.paytm.android.chat.Bv3FS.z3luKc(this, Kc.AAnYcst.surface4);
        getWindow().setStatusBarColor(iZ3luKc);
        unpHX(iZ3luKc, !isDarkMode);
    }

    public static final Unit oBgel(APCProfile aPCProfile, String str) {
        List listOqgjooY;
        APCAddMembersActivity.Companion mY3jR = APCAddMembersActivity.INSTANCE;
        int iHLnhOuCL = aPCProfile.a3NdtE().getChatGroupMaxMembers();
        p672w2.U080F u080fPOWyalWZ = aPCProfile.a3NdtE().getChannel();
        mY3jR.eszJ2B0a(aPCProfile, str, iHLnhOuCL - ((u080fPOWyalWZ == null || (listOqgjooY = u080fPOWyalWZ.oqgjooY()) == null) ? 0 : listOqgjooY.size()));
        return Unit.INSTANCE;
    }

    public static final androidx.lifecycle.KpPYc30.RFQ3AA8 rVUZ0kT(APCProfile aPCProfile) {
        return aPCProfile.fdmP9GD();
    }

    private final String rezJjFJo() {
        p217h2.MY3jR mY3jRYmaVJO = ymaVJO();
        MPCChatSourceTracker source = mY3jRYmaVJO != null ? mY3jRYmaVJO.getSource() : null;
        if (source == null) {
            p217h2.MY3jR mY3jRYmaVJO2 = ymaVJO();
            if ((mY3jRYmaVJO2 != null ? mY3jRYmaVJO2.getDlSource() : null) == null) {
                return "to_chat_CHAT_chatProfileScreen";
            }
            p217h2.MY3jR mY3jRYmaVJO3 = ymaVJO();
            return "to_chat_" + (mY3jRYmaVJO3 != null ? mY3jRYmaVJO3.getDlSource() : null);
        }
        String str = source.getAnLabels().get("event_category");
        if (str != null) {
            return str;
        }
        if (source.getName() == null) {
            return "to_chat_" + source.getVerticalID();
        }
        return "to_chat_" + source.getVerticalID() + "_" + source.getName();
    }

    public static final void sxFvHXY(APCProfile aPCProfile, String str, String str2, View view) {
        aPCProfile.oXeC8(str, str2);
        ConfirmationBottomSheet confirmationBottomSheet = aPCProfile.makeAdminConfirmationDialog;
        if (confirmationBottomSheet != null) {
            confirmationBottomSheet.aXYSYCVY();
        }
    }

    public static final Unit uvpAZ(APCProfile aPCProfile) {
        aPCProfile.loUCr();
        return Unit.INSTANCE;
    }

    public static final Unit v8p4FNN(APCProfile aPCProfile, PayButtonView.Type it2) {
        String strSgsBv;
        String strFIz14cTt;
        Intrinsics.checkNotNullParameter(it2, "it");
        int i10 = AAnYcst.eszJ2B0a[((Y2.O5Z56VT6) aPCProfile.a3NdtE().getState().getValue()).ivfTYNl().oZ7qYn().ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                String strKD6QDVn = aPCProfile.a3NdtE().kD6QDVn();
                if (strKD6QDVn != null && !StringsKt.isBlank(strKD6QDVn)) {
                    aPCProfile.nimiGA().osx7Pl0E(aPCProfile, strKD6QDVn);
                }
                aPCProfile.catQJwg();
            } else if (i10 == 3 && (strSgsBv = aPCProfile.a3NdtE().sgsBv()) != null && !StringsKt.isBlank(strSgsBv)) {
                aPCProfile.nimiGA().osx7Pl0E(aPCProfile, strSgsBv);
                R2.N1vNRFSd n1vNRFSdJm5yZfKh = aPCProfile.jm5yZfKh();
                R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.CHAT_SELF_TRANSFER_CTA_CLICK;
                String str = (String) R2.N1vNRFSd.rtsRj(aPCProfile.jm5yZfKh(), aPCProfile.a3NdtE().getChannel(), null, 2, null).getFirst();
                String strValueOf = String.valueOf(aPCProfile.gmzPK().yxejkub());
                String strDUI84 = com.paytm.android.chat.Bv3FS.dUI84(aPCProfile.ymaVJO(), "Chat");
                p672w2.U080F u080fPOWyalWZ = aPCProfile.a3NdtE().getChannel();
                if (u080fPOWyalWZ == null || (strFIz14cTt = u080fPOWyalWZ.fIz14cTt()) == null) {
                    strFIz14cTt = "N/A";
                }
                R2.N1vNRFSd.qLLw0g(n1vNRFSdJm5yZfKh, "chat-profile-screen", w7Cnq5, "main-chat-screen", str, "Profile", strValueOf, strDUI84, strFIz14cTt, null, null, null, 1792, null);
            }
        } else if (aPCProfile.gmzPK().rJCQt16()) {
            aPCProfile.mEx3H(new Y2.VI3TfJlk.N1vNRFSd("Profile"));
        } else {
            com.paytm.android.chat.utils.UvR31Td.zDWsfFRp(aPCProfile.getString(com.paytm.android.chat.LksRT6.chat_no_internet_try_again), 3000);
        }
        return Unit.INSTANCE;
    }

    public static final Unit x1WJE9FH(APCProfile aPCProfile, String str) {
        aPCProfile.ngYtJ1cC(str);
        return Unit.INSTANCE;
    }

    public static final void xdu68(APCProfile aPCProfile, Y2.SFMiYa sFMiYa, String str, String str2, View view) {
        aPCProfile.a3NdtE().vZVj6pRS(sFMiYa);
        aPCProfile.oXeC8(str, str2);
        ConfirmationBottomSheet confirmationBottomSheet = aPCProfile.removeUserConfirmationDialog;
        if (confirmationBottomSheet != null) {
            confirmationBottomSheet.aXYSYCVY();
        }
    }

    public static final void yhZm6(APCProfile aPCProfile, String str, String str2, View view) {
        aPCProfile.oXeC8(str, str2);
        ConfirmationBottomSheet confirmationBottomSheet = aPCProfile.dismissAsAdminConfirmationDialog;
        if (confirmationBottomSheet != null) {
            confirmationBottomSheet.aXYSYCVY();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p217h2.MY3jR ymaVJO() {
        return (p217h2.MY3jR) this.launchParams.getValue();
    }

    public static final Unit zECWbFJ(APCProfile aPCProfile) {
        Toast.makeText(aPCProfile, aPCProfile.getString(com.paytm.android.chat.LksRT6.chat_module_need_contact_permission), 0).show();
        return Unit.INSTANCE;
    }

    public static final void zQo6G(APCProfile aPCProfile, Y2.SFMiYa sFMiYa, String str, String str2, View view) {
        aPCProfile.a3NdtE().lfkSI(sFMiYa);
        aPCProfile.oXeC8(str, str2);
        ConfirmationBottomSheet confirmationBottomSheet = aPCProfile.dismissAsAdminConfirmationDialog;
        if (confirmationBottomSheet != null) {
            confirmationBottomSheet.aXYSYCVY();
        }
    }

    public VPCProfile a3NdtE() {
        return (VPCProfile) this.viewModel.getValue();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.paytm.android.chat.view.AttachBottomSheet.MY3jR
    public void ajI4U(String position) {
        MPCChatSourceTracker mPCChatSourceTracker;
        String dlSource;
        MPCChatSourceTracker source;
        String strFIz14cTt;
        MPCChatSourceTracker mPCChatSourceTracker2;
        String dlSource2;
        AttachBottomSheet attachBottomSheet = this.mAttachBottomSheet;
        if (attachBottomSheet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAttachBottomSheet");
            attachBottomSheet = null;
        }
        attachBottomSheet.eszJ2B0a();
        if (position != null) {
            switch (position.hashCode()) {
                case -1821627620:
                    if (position.equals("Make Group Admin")) {
                        nZA6mbkU("Make Group Admin");
                        break;
                    }
                    break;
                case 2099064:
                    if (position.equals("Chat")) {
                        z8FYmQ("Chat");
                        String str = (String) R2.N1vNRFSd.rtsRj(jm5yZfKh(), a3NdtE().getChannel(), null, 2, null).getFirst();
                        String str2 = str == null ? "N/A" : str;
                        R2.N1vNRFSd n1vNRFSdJm5yZfKh = jm5yZfKh();
                        R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.EXISTING_CHAT_CLICK;
                        String str3 = this.currentlyClickedGroupMemberName;
                        String str4 = str3 == null ? "N/A" : str3;
                        p672w2.U080F u080fPOWyalWZ = a3NdtE().getChannel();
                        n1vNRFSdJm5yZfKh.rjljd6i("chat-home-screen", w7Cnq5, str2, "N/A", "N/A", str4, (u080fPOWyalWZ == null || (strFIz14cTt = u080fPOWyalWZ.fIz14cTt()) == null) ? "N/A" : strFIz14cTt, "GroupProfile");
                        com.paytm.android.chat.GU39Hcg gU39HcgBHQIPFRl = bHQIPFRl();
                        ChatPayeeUser chatPayeeUser = this.currentUserAttachedToBS;
                        String str5 = this.currentlyClickedUserSendBirdId;
                        p217h2.MY3jR mY3jRYmaVJO = ymaVJO();
                        if (mY3jRYmaVJO == null || (source = mY3jRYmaVJO.getSource()) == null) {
                            p217h2.MY3jR mY3jRYmaVJO2 = ymaVJO();
                            mPCChatSourceTracker = new MPCChatSourceTracker((mY3jRYmaVJO2 == null || (dlSource = mY3jRYmaVJO2.getDlSource()) == null) ? "chatProfileScreen" : dlSource, CJRCommonNetworkCall.VerticalId.CHAT, null, null, 12, null);
                        } else {
                            mPCChatSourceTracker = source;
                        }
                        gU39HcgBHQIPFRl.ceTXybVl(this, chatPayeeUser, str5, mPCChatSourceTracker, "interface");
                        break;
                    }
                    break;
                case 982453125:
                    if (position.equals("Remove From Group")) {
                        eYV4OT("Remove From Group");
                        break;
                    }
                    break;
                case 1093719854:
                    if (position.equals("View Profile")) {
                        z8FYmQ("View Profile");
                        com.paytm.android.chat.GU39Hcg gU39HcgBHQIPFRl2 = bHQIPFRl();
                        ChatPayeeUser chatPayeeUser2 = this.currentUserAttachedToBS;
                        String str6 = this.currentlyClickedUserSendBirdId;
                        p217h2.MY3jR mY3jRYmaVJO3 = ymaVJO();
                        if (mY3jRYmaVJO3 == null || (mPCChatSourceTracker2 = mY3jRYmaVJO3.getSource()) == null) {
                            p217h2.MY3jR mY3jRYmaVJO4 = ymaVJO();
                            mPCChatSourceTracker2 = new MPCChatSourceTracker((mY3jRYmaVJO4 == null || (dlSource2 = mY3jRYmaVJO4.getDlSource()) == null) ? "chatProfileScreen" : dlSource2, CJRCommonNetworkCall.VerticalId.CHAT, null, null, 12, null);
                        }
                        gU39HcgBHQIPFRl2.fIz14cTt(this, chatPayeeUser2, str6, "GroupProfile", mPCChatSourceTracker2, "interface");
                    }
                    break;
                case 1953133239:
                    if (position.equals("Dismiss as Admin")) {
                        tGEOvI2("Dismiss as Admin");
                        break;
                    }
                    break;
            }
        }
    }

    public final com.paytm.android.chat.GU39Hcg bHQIPFRl() {
        com.paytm.android.chat.GU39Hcg gU39Hcg = this.genericChatInteractionHelper;
        if (gU39Hcg != null) {
            return gU39Hcg;
        }
        Intrinsics.throwUninitializedPropertyAccessException("genericChatInteractionHelper");
        return null;
    }

    public final void catQJwg() {
        String strFIz14cTt;
        R2.N1vNRFSd n1vNRFSdJm5yZfKh = jm5yZfKh();
        R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.EBD_CTA_CLICK;
        String str = (String) R2.N1vNRFSd.rtsRj(jm5yZfKh(), a3NdtE().getChannel(), null, 2, null).getFirst();
        String strValueOf = String.valueOf(gmzPK().yxejkub());
        String strDUI84 = com.paytm.android.chat.Bv3FS.dUI84(ymaVJO(), "Chat");
        p672w2.U080F u080fPOWyalWZ = a3NdtE().getChannel();
        if (u080fPOWyalWZ == null || (strFIz14cTt = u080fPOWyalWZ.fIz14cTt()) == null) {
            strFIz14cTt = "N/A";
        }
        R2.N1vNRFSd.qLLw0g(n1vNRFSdJm5yZfKh, "chat-profile-screen", w7Cnq5, "main-chat-screen", str, "Profile", strValueOf, strDUI84, strFIz14cTt, null, null, null, 1792, null);
    }

    public final void dxmdhl6(com.paytm.android.chat.usecase.groups.NUIvmoc inviteData) {
        String str;
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.setType("text/plain");
        if (StringsKt.isBlank(inviteData.eszJ2B0a())) {
            str = "";
        } else {
            str = " '" + inviteData.eszJ2B0a() + "'";
        }
        intent.putExtra("android.intent.extra.TEXT", qH1ZRC().zDWsfFRp(com.paytm.android.chat.LksRT6.chat_link_invitation_message, str, inviteData.aXYSYCVY()));
        startActivity(Intent.createChooser(intent, "Choose app"));
    }

    public final void eYV4OT(final String ctaTitle) {
        final Y2.SFMiYa sFMiYa = this.selectGroupMemberUIData;
        if (sFMiYa != null) {
            ConfirmationBottomSheet confirmationBottomSheet = this.removeUserConfirmationDialog;
            if (confirmationBottomSheet != null) {
                confirmationBottomSheet.aXYSYCVY();
            }
            this.removeUserConfirmationDialog = new ConfirmationBottomSheet(this);
            String string = getString(com.paytm.android.chat.LksRT6.chat_are_you_sure_want_to_remove_from_group);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(string, Arrays.copyOf(new Object[]{sFMiYa.ivfTYNl()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            ConfirmationBottomSheet confirmationBottomSheet2 = this.removeUserConfirmationDialog;
            if (confirmationBottomSheet2 != null) {
                confirmationBottomSheet2.setTitle(str);
                final String string2 = getString(com.paytm.android.chat.LksRT6.chat_yes_remove_from_group);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                int i10 = com.paytm.android.chat.LksRT6.chat_text_cancel;
                final String string3 = getString(i10);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                confirmationBottomSheet2.setPrimaryBtn(string2, new View.OnClickListener() { // from class: com.paytm.android.chat.activity.FtRxP0tp
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        APCProfile.xdu68(this.njNibPNp, sFMiYa, ctaTitle, string2, view);
                    }
                });
                confirmationBottomSheet2.setSecondaryBtn(getString(i10), new View.OnClickListener() { // from class: com.paytm.android.chat.activity.VaiTyLF
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        APCProfile.cHqesYC(this.njNibPNp, ctaTitle, string3, view);
                    }
                });
                confirmationBottomSheet2.rjljd6i();
                z8FYmQ(ctaTitle);
                jpIDt(ctaTitle);
            }
        }
    }

    public final void fNlKEW8() {
        String strFIz14cTt;
        MPCChatSourceTracker source;
        p217h2.MY3jR mY3jRYmaVJO = ymaVJO();
        if (mY3jRYmaVJO != null) {
            mY3jRYmaVJO.getSource();
        }
        p217h2.MY3jR mY3jRYmaVJO2 = ymaVJO();
        MPCPulseFlow pulseFlow = (mY3jRYmaVJO2 == null || (source = mY3jRYmaVJO2.getSource()) == null) ? null : source.getPulseFlow(com.paytm.android.chat.Bv3FS.dUI84(ymaVJO(), "Chat"));
        String strRezJjFJo = rezJjFJo();
        R2.N1vNRFSd n1vNRFSdJm5yZfKh = jm5yZfKh();
        R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.MT_PAY_CTA_CLICK;
        if (pulseFlow == null || (strFIz14cTt = pulseFlow.getLabel4()) == null) {
            p672w2.U080F u080fPOWyalWZ = a3NdtE().getChannel();
            strFIz14cTt = u080fPOWyalWZ != null ? u080fPOWyalWZ.fIz14cTt() : null;
            if (strFIz14cTt == null) {
                strFIz14cTt = "N/A";
            }
        }
        R2.N1vNRFSd.qLLw0g(n1vNRFSdJm5yZfKh, strRezJjFJo, w7Cnq5, "/mt_main_chat_screen", "Profile", "no", "", strFIz14cTt, pulseFlow != null ? pulseFlow.getLabel5() : null, pulseFlow != null ? pulseFlow.getLabel6() : null, null, null, 1536, null);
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

    public final void idA9qq() {
        List listOqgjooY;
        String strCSLNcU = a3NdtE().getChannelUrl();
        if (strCSLNcU == null || StringsKt.isBlank(strCSLNcU)) {
            return;
        }
        if (!p497q7.VX4rr.eLbhX59K(this)) {
            oXxpXY(strCSLNcU);
            return;
        }
        APCAddMembersActivity.Companion mY3jR = APCAddMembersActivity.INSTANCE;
        int iHLnhOuCL = a3NdtE().getChatGroupMaxMembers();
        p672w2.U080F u080fPOWyalWZ = a3NdtE().getChannel();
        mY3jR.eszJ2B0a(this, strCSLNcU, iHLnhOuCL - ((u080fPOWyalWZ == null || (listOqgjooY = u080fPOWyalWZ.oqgjooY()) == null) ? 0 : listOqgjooY.size()));
    }

    @Override // com.paytm.android.chat.base.APCComposeBaseActivity
    public void init() {
        T2.MY3jR.eszJ2B0a.eImdmIyv();
        a3NdtE().xh7Miikf();
        yfybksym();
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new RFQ3AA8(null), 3, null);
    }

    @Override // com.paytm.android.chat.base.APCComposeBaseActivity
    public boolean jjhZYMmG() {
        return true;
    }

    public final R2.N1vNRFSd jm5yZfKh() {
        R2.N1vNRFSd n1vNRFSd = this.analyticsManager;
        if (n1vNRFSd != null) {
            return n1vNRFSd;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsManager");
        return null;
    }

    public final void jpIDt(String ctaTitle) {
        R2.N1vNRFSd.uTIfLNK0(jm5yZfKh(), "chat-profile-screen", R2.W7Cnq5.CHAT_CONFIRMATION_POP_UP, new String[]{"Profile", ctaTitle}, null, null, 24, null);
    }

    public final void k1LND7E1(Y2.SFMiYa user, List listOfDataHolder) {
        AttachBottomSheet attachBottomSheet;
        Object next;
        if (!a3NdtE().um2Aw().contains(user.oZ7qYn())) {
            a3NdtE().nuVNgEgU(qH1ZRC().getString(com.paytm.android.chat.LksRT6.chat_group_profile_non_clickable_profile_text), com.paytm.android.chat.utils.UjGBKKw.ERROR);
            return;
        }
        Iterator it2 = a3NdtE().getListOfGroupMembers().iterator();
        do {
            attachBottomSheet = null;
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Intrinsics.areEqual(((p217h2.TPlO3) next).rJCQt16(), user.aXYSYCVY()));
        p217h2.TPlO3 tPlO3 = (p217h2.TPlO3) next;
        if (tPlO3 != null) {
            this.selectGroupMemberUIData = user;
            this.currentUserAttachedToBS = tPlO3.q1ORKN();
            this.currentlyClickedUserSendBirdId = user.aXYSYCVY();
            this.currentlyClickedGroupMemberName = user.ivfTYNl();
            AttachBottomSheet attachBottomSheet2 = this.mAttachBottomSheet;
            if (attachBottomSheet2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAttachBottomSheet");
                attachBottomSheet2 = null;
            }
            attachBottomSheet2.setTitle(user.ivfTYNl());
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.addAll(qg4zObi());
            linkedHashSet.addAll(listOfDataHolder);
            AttachBottomSheet attachBottomSheet3 = this.mAttachBottomSheet;
            if (attachBottomSheet3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAttachBottomSheet");
            } else {
                attachBottomSheet = attachBottomSheet3;
            }
            attachBottomSheet.eLbhX59K(CollectionsKt.toList(linkedHashSet));
            mOqPmzTu();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void loUCr() {
        String strZlPyDfl;
        String dlSource;
        MPCChatSourceTracker mPCChatSourceTracker;
        MPCChatSourceTracker source;
        String strFIz14cTt;
        p672w2.U080F u080fPOWyalWZ = a3NdtE().getChannel();
        if (u080fPOWyalWZ == null || (strZlPyDfl = u080fPOWyalWZ.zlPyDfl()) == null) {
            strZlPyDfl = "";
        }
        R2.N1vNRFSd n1vNRFSdJm5yZfKh = jm5yZfKh();
        R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.EXISTING_CHAT_CLICK;
        String[] strArr = new String[6];
        strArr[0] = jm5yZfKh().jAM6dcNA(a3NdtE().getChannel(), null).getFirst();
        String str = "N/A";
        strArr[1] = "N/A";
        strArr[2] = "N/A";
        if (StringsKt.isBlank(strZlPyDfl)) {
            strZlPyDfl = "N/A";
        }
        strArr[3] = strZlPyDfl;
        p672w2.U080F u080fPOWyalWZ2 = a3NdtE().getChannel();
        if (u080fPOWyalWZ2 != null && (strFIz14cTt = u080fPOWyalWZ2.fIz14cTt()) != null) {
            str = strFIz14cTt;
        }
        strArr[4] = str;
        strArr[5] = "Profile";
        n1vNRFSdJm5yZfKh.rjljd6i("chat-home-screen", w7Cnq5, strArr);
        String strCSLNcU = a3NdtE().getChannelUrl();
        if (strCSLNcU == null || StringsKt.isBlank(strCSLNcU)) {
            return;
        }
        com.paytm.android.chat.GU39Hcg gU39HcgBHQIPFRl = bHQIPFRl();
        p217h2.MY3jR mY3jRYmaVJO = ymaVJO();
        if (mY3jRYmaVJO == null || (source = mY3jRYmaVJO.getSource()) == null) {
            p217h2.MY3jR mY3jRYmaVJO2 = ymaVJO();
            if (mY3jRYmaVJO2 == null || (dlSource = mY3jRYmaVJO2.getDlSource()) == null) {
                dlSource = "chatProfileScreen";
            }
            mPCChatSourceTracker = new MPCChatSourceTracker(dlSource, CJRCommonNetworkCall.VerticalId.CHAT, null, null, 12, null);
        } else {
            mPCChatSourceTracker = source;
        }
        com.paytm.android.chat.GU39Hcg.egsKh(gU39HcgBHQIPFRl, this, strCSLNcU, null, false, mPCChatSourceTracker, "interface", false, 76, null);
    }

    public final void mEx3H(Y2.VI3TfJlk.N1vNRFSd profilePayButtonState) {
        p672w2.U080F u080fPOWyalWZ;
        if (!com.paytm.android.chat.utils.JmXmcSi.eszJ2B0a() || (u080fPOWyalWZ = a3NdtE().getChannel()) == null) {
            return;
        }
        a3NdtE().vX83xAS8(profilePayButtonState.aXYSYCVY(), profilePayButtonState.eLbhX59K(), u080fPOWyalWZ);
        fNlKEW8();
    }

    public final void mOqPmzTu() {
        R2.N1vNRFSd.uTIfLNK0(jm5yZfKh(), "chat-profile-screen", R2.W7Cnq5.CHAT_OPEN_KEBAB_MENU_OPTION_BOTTOM_SHEET, new String[]{"Profile"}, null, null, 24, null);
    }

    public final void nZA6mbkU(final String ctaTitle) {
        final Y2.SFMiYa sFMiYa = this.selectGroupMemberUIData;
        if (sFMiYa != null) {
            ConfirmationBottomSheet confirmationBottomSheet = this.makeAdminConfirmationDialog;
            if (confirmationBottomSheet != null) {
                confirmationBottomSheet.aXYSYCVY();
            }
            this.makeAdminConfirmationDialog = new ConfirmationBottomSheet(this);
            String string = getString(com.paytm.android.chat.LksRT6.chat_are_you_sure_want_to_make_admin);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(string, Arrays.copyOf(new Object[]{sFMiYa.ivfTYNl()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            ConfirmationBottomSheet confirmationBottomSheet2 = this.makeAdminConfirmationDialog;
            if (confirmationBottomSheet2 != null) {
                confirmationBottomSheet2.setTitle(str);
                final String string2 = getString(com.paytm.android.chat.LksRT6.chat_yes_make_an_admin);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                final String string3 = getString(com.paytm.android.chat.LksRT6.chat_text_cancel);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                confirmationBottomSheet2.setPrimaryBtn(string2, new View.OnClickListener() { // from class: com.paytm.android.chat.activity.D4KLUvX
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        APCProfile.awwDYus(this.njNibPNp, sFMiYa, ctaTitle, string2, view);
                    }
                });
                confirmationBottomSheet2.setSecondaryBtn(string3, new View.OnClickListener() { // from class: com.paytm.android.chat.activity.KpPYc30
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        APCProfile.sxFvHXY(this.njNibPNp, ctaTitle, string3, view);
                    }
                });
                confirmationBottomSheet2.rjljd6i();
                z8FYmQ(ctaTitle);
                jpIDt(ctaTitle);
            }
        }
    }

    public final void ncaY0ovd() {
        ConfirmationBottomSheet confirmationBottomSheet = this.leaveAndDeleteConfirmationDialog;
        if (confirmationBottomSheet != null) {
            confirmationBottomSheet.aXYSYCVY();
        }
        this.leaveAndDeleteConfirmationDialog = new ConfirmationBottomSheet(this);
        String string = getString(com.paytm.android.chat.LksRT6.chat_are_you_sure_want_to_leave_and_delete_group);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        p672w2.U080F u080fPOWyalWZ = a3NdtE().getChannel();
        String str = String.format(string, Arrays.copyOf(new Object[]{u080fPOWyalWZ != null ? u080fPOWyalWZ.aB0u11() : null}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ConfirmationBottomSheet confirmationBottomSheet2 = this.leaveAndDeleteConfirmationDialog;
        if (confirmationBottomSheet2 != null) {
            confirmationBottomSheet2.setTitle(str);
            final String string2 = getString(com.paytm.android.chat.LksRT6.chat_yes_leave_and_delete_group);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            final String string3 = getString(com.paytm.android.chat.LksRT6.chat_text_cancel);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            int i10 = com.paytm.android.chat.LksRT6.chat_leave_group;
            final String string4 = getString(i10);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            confirmationBottomSheet2.setPrimaryBtn(string2, new View.OnClickListener() { // from class: com.paytm.android.chat.activity.ZIAa4n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    APCProfile.kizXFy(this.njNibPNp, string4, string2, view);
                }
            });
            confirmationBottomSheet2.setSecondaryBtn(string3, new View.OnClickListener() { // from class: com.paytm.android.chat.activity.FjjWA4N
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    APCProfile.eKMa02P(this.njNibPNp, string4, string3, view);
                }
            });
            String string5 = getString(i10);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            jpIDt(string5);
            confirmationBottomSheet2.rjljd6i();
        }
    }

    public final void ngYtJ1cC(String deepLink) {
        p672w2.U080F u080fPOWyalWZ;
        p217h2.GU39Hcg gU39HcgCeTXybVl;
        ChatType chatTypeEszJ2B0a;
        String strName;
        String strFIz14cTt;
        if (deepLink != null) {
            R2.N1vNRFSd n1vNRFSdJm5yZfKh = jm5yZfKh();
            R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.VERTICAL_CTA_CLICK;
            p672w2.U080F u080fPOWyalWZ2 = a3NdtE().getChannel();
            String str = "";
            if ((u080fPOWyalWZ2 != null && u080fPOWyalWZ2.gGesuy64()) || (u080fPOWyalWZ = a3NdtE().getChannel()) == null || (gU39HcgCeTXybVl = u080fPOWyalWZ.ceTXybVl()) == null || (chatTypeEszJ2B0a = gU39HcgCeTXybVl.eszJ2B0a()) == null || (strName = chatTypeEszJ2B0a.name()) == null) {
                strName = "";
            }
            p672w2.U080F u080fPOWyalWZ3 = a3NdtE().getChannel();
            if (u080fPOWyalWZ3 != null && (strFIz14cTt = u080fPOWyalWZ3.fIz14cTt()) != null) {
                str = strFIz14cTt;
            }
            n1vNRFSdJm5yZfKh.rjljd6i("chat-profile-screen", w7Cnq5, strName, str);
            nimiGA().osx7Pl0E(this, deepLink);
        }
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity
    public void nhkrxQ() {
        super.nhkrxQ();
        Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
        Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
        lF33E(boolAkPTh9t.booleanValue());
    }

    public final void oXeC8(String ctaText, String confirmationCTAText) {
        R2.N1vNRFSd.uTIfLNK0(jm5yZfKh(), "chat-profile-screen", R2.W7Cnq5.CHAT_CONFIRMATION_POP_UP_CLICK, new String[]{"Profile", ctaText, confirmationCTAText}, null, null, 24, null);
    }

    public final void oXxpXY(final String channelUrl) {
        p126e3.RFQ3AA8.zDWsfFRp(this, "chat-home-screen", new Function0() { // from class: com.paytm.android.chat.activity.CuakH3s9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return APCProfile.oBgel(this.njNibPNp, channelUrl);
            }
        }, new Function0() { // from class: com.paytm.android.chat.activity.IJQvNt
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return APCProfile.zECWbFJ(this.njNibPNp);
            }
        }, null, 16, null);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (((Y2.O5Z56VT6) a3NdtE().getState().getValue()).qLLw0g()) {
            a3NdtE().jU0WYe(false);
        } else {
            super.onBackPressed();
        }
    }

    public final void pWVfDNv(boolean existing) {
        jm5yZfKh().rjljd6i("chat-profile-screen", R2.W7Cnq5.ADD_CONTACT_CTA_CLICK, "Profile", existing ? "Existing Contact" : "New Contact");
    }

    public final p126e3.LNd998w qH1ZRC() {
        p126e3.LNd998w lNd998w = this.utilityUseCase;
        if (lNd998w != null) {
            return lNd998w;
        }
        Intrinsics.throwUninitializedPropertyAccessException("utilityUseCase");
        return null;
    }

    public final List qg4zObi() {
        return (List) this.bottomSheetList.getValue();
    }

    public final void rnrPz2FW() {
        nimiGA().osx7Pl0E(this, njNibPNp().hOK23P5());
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity
    public void sRtu3PUY() {
        N2.MY3jR.eszJ2B0a().n84TFkA9(this);
        VPCProfile vPCProfileA3NdtE = a3NdtE();
        String stringExtra = getIntent().getStringExtra("channelUrl");
        vPCProfileA3NdtE.p7HVIC(stringExtra != null ? com.paytm.android.chat.Bv3FS.gA0EO(stringExtra) : null);
        a3NdtE().adXMZ((ChatPayeeUser) getIntent().getSerializableExtra("receiver"));
        a3NdtE().cD2sVQK(ymaVJO());
        VPCProfile vPCProfileA3NdtE2 = a3NdtE();
        String strH8vFiYqL = h8vFiYqL();
        if (strH8vFiYqL == null) {
            strH8vFiYqL = "";
        }
        vPCProfileA3NdtE2.pVONR3(strH8vFiYqL);
    }

    @Override // com.paytm.android.chat.base.APCComposeBaseActivity
    public void tEbMphw(androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1310733460);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1310733460, i11, -1, "com.paytm.android.chat.activity.APCProfile.Compose (APCProfile.kt:124)");
            }
            VPCProfile vPCProfileA3NdtE = a3NdtE();
            sFMiYaMK94T.rJCQt16(5004770);
            boolean zANB31q = sFMiYaMK94T.aNB31q(this);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: com.paytm.android.chat.activity.ZnYtB8l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return APCProfile.jMJwZ(this.njNibPNp);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            Function0 function0 = (Function0) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(5004770);
            boolean zANB31q2 = sFMiYaMK94T.aNB31q(this);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.activity.PNhZ1c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return APCProfile.uvpAZ(this.njNibPNp);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            Function0 function1 = (Function0) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(5004770);
            boolean zANB31q3 = sFMiYaMK94T.aNB31q(this);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zANB31q3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.activity.ROakya
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return APCProfile.v8p4FNN(this.njNibPNp, (PayButtonView.Type) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            Function1 function2 = (Function1) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(5004770);
            boolean zANB31q4 = sFMiYaMK94T.aNB31q(this);
            Object objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (zANB31q4 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.activity.CPitRVD
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return APCProfile.jLPNJQ(this.njNibPNp);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            Function0 function3 = (Function0) objSgXstV4;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(5004770);
            boolean zANB31q5 = sFMiYaMK94T.aNB31q(this);
            Object objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (zANB31q5 || objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV5 = new Function1() { // from class: com.paytm.android.chat.activity.BcXKTU
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return APCProfile.x1WJE9FH(this.njNibPNp, (String) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            Function1 function4 = (Function1) objSgXstV5;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(5004770);
            boolean zANB31q6 = sFMiYaMK94T.aNB31q(this);
            Object objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (zANB31q6 || objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV6 = new Function2() { // from class: com.paytm.android.chat.activity.AjKBk
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return APCProfile.d2pAT(this.njNibPNp, (String) obj, (String) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            sFMiYaMK94T.uYRSwDm();
            NZ3tK.pwNLHN6(vPCProfileA3NdtE, function0, function1, function2, function3, function4, (Function2) objSgXstV6, sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.activity.Wg91SLQ
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return APCProfile.kZTVc(this.njNibPNp, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void tGEOvI2(final String ctaTitle) {
        final Y2.SFMiYa sFMiYa = this.selectGroupMemberUIData;
        if (sFMiYa != null) {
            ConfirmationBottomSheet confirmationBottomSheet = this.dismissAsAdminConfirmationDialog;
            if (confirmationBottomSheet != null) {
                confirmationBottomSheet.aXYSYCVY();
            }
            this.dismissAsAdminConfirmationDialog = new ConfirmationBottomSheet(this);
            String string = getString(com.paytm.android.chat.LksRT6.chat_are_you_sure_want_to_dismiss_as_admin);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(string, Arrays.copyOf(new Object[]{sFMiYa.ivfTYNl()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            ConfirmationBottomSheet confirmationBottomSheet2 = this.dismissAsAdminConfirmationDialog;
            if (confirmationBottomSheet2 != null) {
                confirmationBottomSheet2.setTitle(str);
                final String string2 = getString(com.paytm.android.chat.LksRT6.chat_yes_dismiss_as_admin);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                final String string3 = getString(com.paytm.android.chat.LksRT6.chat_text_cancel);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                confirmationBottomSheet2.setPrimaryBtn(string2, new View.OnClickListener() { // from class: com.paytm.android.chat.activity.TPlO3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        APCProfile.zQo6G(this.njNibPNp, sFMiYa, ctaTitle, string2, view);
                    }
                });
                confirmationBottomSheet2.setSecondaryBtn(string3, new View.OnClickListener() { // from class: com.paytm.android.chat.activity.Q5YIo
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        APCProfile.yhZm6(this.njNibPNp, ctaTitle, string3, view);
                    }
                });
                confirmationBottomSheet2.rjljd6i();
                z8FYmQ(ctaTitle);
                jpIDt(ctaTitle);
            }
        }
    }

    public final void ut8kMkOs() {
        if (!Intrinsics.areEqual(getPackageName(), "com.example.paytmchat")) {
            nimiGA().osx7Pl0E(this, "paytmmp://paytmupdate?featuretype=chat");
            return;
        }
        Intent intent = new Intent(this, (Class<?>) PaytmChatMainActivity.class);
        intent.addFlags(67108864);
        startActivity(intent);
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

    public final void wPmIc(int colorRes, boolean isLight) {
        int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(this, colorRes);
        jac3rpKK(iELbhX59K, isLight);
        unpHX(iELbhX59K, isLight);
    }

    public final void y2LsG(p672w2.U080F channel) {
        ChatRenameGroupBS chatRenameGroupBS = new ChatRenameGroupBS(new ContextThemeWrapper(this, Uc.AAnYcst.aXYSYCVY(false)));
        ChannelMetaData channelMetaDataPXVfQS = channel.pXVfQS();
        NamingBehaviour namingBehaviour = channelMetaDataPXVfQS != null ? channelMetaDataPXVfQS.getNamingBehaviour() : null;
        chatRenameGroupBS.setTitle((namingBehaviour == null ? -1 : AAnYcst.aXYSYCVY[namingBehaviour.ordinal()]) == 1 ? "" : ((Y2.O5Z56VT6) a3NdtE().getState().getValue()).ivfTYNl().osx7Pl0E());
        chatRenameGroupBS.setBottomSheetTitle(com.paytm.android.chat.Bv3FS.gA0EO(nimiGA().zDWsfFRp("chat_group_name")));
        chatRenameGroupBS.setBottomSheetContent(com.paytm.android.chat.Bv3FS.gA0EO(nimiGA().zDWsfFRp("chat_group_name_desc")));
        chatRenameGroupBS.uYRSwDm();
        chatRenameGroupBS.setClickListener(new LNd998w(chatRenameGroupBS));
        chatRenameGroupBS.rjljd6i();
    }

    public final void yfybksym() {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(this, Uc.AAnYcst.aXYSYCVY(false));
        this.mAttachBottomSheet = new AttachBottomSheet(contextThemeWrapper, new BottomSheetDialog(contextThemeWrapper), Boolean.TRUE, this);
    }

    public final void z8FYmQ(String ctaTitle) {
        R2.N1vNRFSd.uTIfLNK0(jm5yZfKh(), "chat-profile-screen", R2.W7Cnq5.KEBAB_MENU_OPTION_CLICK, new String[]{"Profile", ctaTitle}, null, null, 24, null);
    }
}
