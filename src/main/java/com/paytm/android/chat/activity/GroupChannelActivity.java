package com.paytm.android.chat.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.ActionBar;
import androidx.fragment.app.FragmentManager;
import com.paytm.android.chat.base.BaseActivity;
import com.paytm.android.chat.view.RoundCornerImageView;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001GB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0003R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\"\u0010)\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u00101\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00108\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b\u0019\u00105\"\u0004\b6\u00107R\"\u0010?\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b#\u0010<\"\u0004\b=\u0010>R\"\u0010F\u001a\u00020@8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\b+\u0010C\"\u0004\bD\u0010E¨\u0006H"}, d2 = {"Lcom/paytm/android/chat/activity/GroupChannelActivity;", "Lcom/paytm/android/chat/base/BaseActivity;", "<init>", "()V", "", "init", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "Landroid/view/MenuItem;", TooltipItemAddressModel.TYPE_ITEM, "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "sRtu3PUY", "Lcom/paytm/android/chat/view/RoundCornerImageView;", "gmzPK", "Lcom/paytm/android/chat/view/RoundCornerImageView;", "profile_pic", "LM2/RFQ3AA8;", "zYD7SXW6", "Lkotlin/Lazy;", "vo5p9AUA", "()LM2/RFQ3AA8;", "binding", "Lcom/paytm/android/chat/data/repository/RFQ3AA8;", "xINpNt2d", "Lcom/paytm/android/chat/data/repository/RFQ3AA8;", "getRepository", "()Lcom/paytm/android/chat/data/repository/RFQ3AA8;", "setRepository", "(Lcom/paytm/android/chat/data/repository/RFQ3AA8;)V", "repository", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "fdmP9GD", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "i2VlO", "()Lcom/paytm/android/chat/managers/syncing/MY3jR;", "setSyncManager", "(Lcom/paytm/android/chat/managers/syncing/MY3jR;)V", "syncManager", "Lcom/paytm/android/chat/managers/connectivity/LNd998w;", "vskcqLTQ", "Lcom/paytm/android/chat/managers/connectivity/LNd998w;", "()Lcom/paytm/android/chat/managers/connectivity/LNd998w;", "setNexusManager", "(Lcom/paytm/android/chat/managers/connectivity/LNd998w;)V", "nexusManager", "Lcom/paytm/android/chat/utils/notification/RFQ3AA8;", "pz7TsV", "Lcom/paytm/android/chat/utils/notification/RFQ3AA8;", "()Lcom/paytm/android/chat/utils/notification/RFQ3AA8;", "setNotificationManager", "(Lcom/paytm/android/chat/utils/notification/RFQ3AA8;)V", "notificationManager", "Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;", "dNE3s", "Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;", "()Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;", "setSharedPrefs", "(Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;)V", "sharedPrefs", "MY3jR", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GroupChannelActivity extends BaseActivity {
    public static boolean ca3iT;
    public static final int zigsCJW = 8;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPrefs;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public com.paytm.android.chat.managers.syncing.MY3jR syncManager;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public RoundCornerImageView profile_pic;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public com.paytm.android.chat.utils.notification.RFQ3AA8 notificationManager;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public com.paytm.android.chat.managers.connectivity.LNd998w nexusManager;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public com.paytm.android.chat.data.repository.RFQ3AA8 repository;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Lazy binding = p341l3.LNd998w.aXYSYCVY(this, AAnYcst.INSTANCE);

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst extends FunctionReferenceImpl implements Function1 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(1, M2.RFQ3AA8.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/paytm/android/chat/databinding/ChatActivityGroupChannelBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final M2.RFQ3AA8 invoke(LayoutInflater p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return M2.RFQ3AA8.eLbhX59K(p10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GroupChannelActivity.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.managers.connectivity.LNd998w lNd998wGmzPK = GroupChannelActivity.this.gmzPK();
                this.label = 1;
                if (lNd998wGmzPK.eLbhX59K("ChannelListActivity", this) == coroutine_suspended) {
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

    private final void init() {
        setSupportActionBar(vo5p9AUA().zYD7SXW6);
        if (getSupportActionBar() != null) {
            ActionBar supportActionBar = getSupportActionBar();
            Intrinsics.checkNotNull(supportActionBar);
            supportActionBar.sMxPLer(true);
            ActionBar supportActionBar2 = getSupportActionBar();
            Intrinsics.checkNotNull(supportActionBar2);
            supportActionBar2.wtGiK9b(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left);
        }
        vo5p9AUA().gmzPK.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.chat.activity.ANdw3bYe
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupChannelActivity.xnFvJEz(this.njNibPNp, view);
            }
        });
        if (ca3iT) {
            sRtu3PUY();
        }
    }

    public static final void xnFvJEz(GroupChannelActivity groupChannelActivity, View view) {
        if (com.paytm.android.chat.utils.JmXmcSi.eszJ2B0a()) {
            groupChannelActivity.sRtu3PUY();
        }
    }

    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR fdmP9GD() {
        com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR = this.sharedPrefs;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPrefs");
        return null;
    }

    public final com.paytm.android.chat.managers.connectivity.LNd998w gmzPK() {
        com.paytm.android.chat.managers.connectivity.LNd998w lNd998w = this.nexusManager;
        if (lNd998w != null) {
            return lNd998w;
        }
        Intrinsics.throwUninitializedPropertyAccessException("nexusManager");
        return null;
    }

    public final com.paytm.android.chat.managers.syncing.MY3jR i2VlO() {
        com.paytm.android.chat.managers.syncing.MY3jR mY3jR = this.syncManager;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("syncManager");
        return null;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 101 && resultCode == -1) {
            String strRtsRj = fdmP9GD().rtsRj();
            ImageView imageView = vo5p9AUA().gmzPK;
            int i10 = com.paytm.android.chat.AXWzg4r.chat_icon_group_chat_deful_contact_pic;
            com.paytm.android.chat.utils.IMpOqqn.zDWsfFRp(this, strRtsRj, imageView, fc6oya3h.RFQ3AA8.osx7Pl0E(this, i10));
            String strRtsRj2 = fdmP9GD().rtsRj();
            RoundCornerImageView roundCornerImageView = this.profile_pic;
            if (roundCornerImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("profile_pic");
                roundCornerImageView = null;
            }
            com.paytm.android.chat.utils.IMpOqqn.zDWsfFRp(this, strRtsRj2, roundCornerImageView, fc6oya3h.RFQ3AA8.osx7Pl0E(this, i10));
        }
    }

    @Override // com.paytm.android.chat.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.lifecycle.IMpOqqn.eszJ2B0a(this).zDWsfFRp(new RFQ3AA8(null));
        setContentView(vo5p9AUA().getRoot());
        getWindow().setBackgroundDrawable(null);
        N2.MY3jR.eszJ2B0a().oyaOvpOs(this);
        z4RQA(i2VlO());
        com.paytm.android.chat.fragment.Gyx10a gyx10aAXYSYCVY = com.paytm.android.chat.fragment.Gyx10a.INSTANCE.aXYSYCVY(false);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        supportFragmentManager.rtsRj().oyaOvpOs(com.paytm.android.chat.JmXmcSi.container_group_channel, gyx10aAXYSYCVY).qLLw0g();
        init();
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

    @Override // com.paytm.android.chat.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        xINpNt2d().eszJ2B0a();
    }

    public final void sRtu3PUY() {
        if (vo5p9AUA().xINpNt2d.wtGiK9b(5)) {
            vo5p9AUA().xINpNt2d.zDWsfFRp(5);
        } else {
            vo5p9AUA().xINpNt2d.myMyVU(5);
        }
    }

    public final M2.RFQ3AA8 vo5p9AUA() {
        return (M2.RFQ3AA8) this.binding.getValue();
    }

    public final com.paytm.android.chat.utils.notification.RFQ3AA8 xINpNt2d() {
        com.paytm.android.chat.utils.notification.RFQ3AA8 rfq3aa8 = this.notificationManager;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("notificationManager");
        return null;
    }
}
