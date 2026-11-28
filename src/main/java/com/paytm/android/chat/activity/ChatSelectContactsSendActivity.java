package com.paytm.android.chat.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.chat.base.BaseActivity;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000e\u0010\u0003J)\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u001b\u0010.\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0014\u0010A\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@¨\u0006B"}, d2 = {"Lcom/paytm/android/chat/activity/ChatSelectContactsSendActivity;", "Lcom/paytm/android/chat/base/BaseActivity;", "<init>", "()V", "", "nhkrxQ", "jac3rpKK", "dUMDR3", "rNBr2J6", "gWHlGdCk", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "", "Lh2/QLaNltKD;", "gmzPK", "Ljava/util/List;", "selectList", "zYD7SXW6", "selectedList", "Lf2/AAnYcst;", "xINpNt2d", "Lf2/AAnYcst;", "allContactsAdapter", "Lf2/LksRT6;", "fdmP9GD", "Lf2/LksRT6;", "selectContactsAdapter", "Landroidx/recyclerview/widget/LinearLayoutManager;", "vskcqLTQ", "Landroidx/recyclerview/widget/LinearLayoutManager;", "linearLayoutManager", "LM2/N1vNRFSd;", "pz7TsV", "Lkotlin/Lazy;", "tEbMphw", "()LM2/N1vNRFSd;", "binding", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "dNE3s", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "tsE7SX", "()Lcom/paytm/android/chat/managers/syncing/MY3jR;", "setSyncManager", "(Lcom/paytm/android/chat/managers/syncing/MY3jR;)V", "syncManager", "Lcom/paytm/android/chat/contact/GU39Hcg;", "i2VlO", "Lcom/paytm/android/chat/contact/GU39Hcg;", "vzUOf", "()Lcom/paytm/android/chat/contact/GU39Hcg;", "setContactsManager", "(Lcom/paytm/android/chat/contact/GU39Hcg;)V", "contactsManager", "rIHX3", "()Lkotlin/Unit;", "isShowSelectedRv", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatSelectContactsSendActivity extends BaseActivity {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public com.paytm.android.chat.managers.syncing.MY3jR syncManager;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public p156f2.LksRT6 selectContactsAdapter;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public com.paytm.android.chat.contact.GU39Hcg contactsManager;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public LinearLayoutManager linearLayoutManager;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public p156f2.AAnYcst allContactsAdapter;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public List selectList = new ArrayList();

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public List selectedList = new ArrayList();

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final Lazy binding = p341l3.LNd998w.aXYSYCVY(this, MY3jR.INSTANCE);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ChatSelectContactsSendActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(ChatSelectContactsSendActivity chatSelectContactsSendActivity, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = chatSelectContactsSendActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(com.paytm.android.chat.contact.W7Cnq5 w7Cnq5, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(w7Cnq5, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.contact.W7Cnq5 w7Cnq5 = (com.paytm.android.chat.contact.W7Cnq5) this.L$0;
                List list = this.this$0.selectList;
                ArrayList arrayListELbhX59K = w7Cnq5.eLbhX59K();
                Intrinsics.checkNotNullExpressionValue(arrayListELbhX59K, "getSelectContacts(...)");
                list.addAll(arrayListELbhX59K);
                TextView emptyViewContent = this.this$0.tEbMphw().zYD7SXW6;
                Intrinsics.checkNotNullExpressionValue(emptyViewContent, "emptyViewContent");
                emptyViewContent.setVisibility(this.this$0.selectList.size() > 0 ? 0 : 8);
                p156f2.AAnYcst aAnYcst = this.this$0.allContactsAdapter;
                if (aAnYcst == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("allContactsAdapter");
                    aAnYcst = null;
                }
                aAnYcst.uTIfLNK0(this.this$0.selectList);
                return Unit.INSTANCE;
            }
        }

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatSelectContactsSendActivity.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWAXYSYCVY = com.paytm.android.chat.utils.AliKj1I.aXYSYCVY(ChatSelectContactsSendActivity.this.vzUOf().aXYSYCVY(com.paytm.android.chat.contact.HicDZW.GET_ALL_CONTACTS), ChatSelectContactsSendActivity.this.getLifecycle(), null, 2, null);
                MY3jR mY3jR = new MY3jR(ChatSelectContactsSendActivity.this, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(hicDZWAXYSYCVY, mY3jR, this) == coroutine_suspended) {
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
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1, M2.N1vNRFSd.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/paytm/android/chat/databinding/ChatActivitySelectContactsBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final M2.N1vNRFSd invoke(LayoutInflater p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return M2.N1vNRFSd.eLbhX59K(p10);
        }
    }

    public static final Unit c7YX1WU9(ChatSelectContactsSendActivity chatSelectContactsSendActivity) {
        chatSelectContactsSendActivity.jac3rpKK();
        return Unit.INSTANCE;
    }

    private final void dUMDR3() {
        tEbMphw().dNE3s.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.chat.activity.QeEV5ji
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatSelectContactsSendActivity.utI2b6(this.njNibPNp, view);
            }
        });
        tEbMphw().vskcqLTQ.setLayoutManager(new LinearLayoutManager(this, 0, false));
        this.linearLayoutManager = new LinearLayoutManager(this, 1, false);
        tEbMphw().fdmP9GD.setLayoutManager(this.linearLayoutManager);
    }

    private final void gWHlGdCk() {
        p156f2.AAnYcst aAnYcst = this.allContactsAdapter;
        p156f2.LksRT6 lksRT6 = null;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("allContactsAdapter");
            aAnYcst = null;
        }
        aAnYcst.mTWLV(new f2.AAnYcst.RFQ3AA8() { // from class: com.paytm.android.chat.activity.S104V
            @Override // f2.AAnYcst.RFQ3AA8
            public final void eszJ2B0a(p217h2.QLaNltKD qLaNltKD) {
                ChatSelectContactsSendActivity.jjhZYMmG(this.eszJ2B0a, qLaNltKD);
            }
        });
        p156f2.LksRT6 lksRT7 = this.selectContactsAdapter;
        if (lksRT7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectContactsAdapter");
        } else {
            lksRT6 = lksRT7;
        }
        lksRT6.qLLw0g(new f2.LksRT6.RFQ3AA8() { // from class: com.paytm.android.chat.activity.Xad7syi
            @Override // f2.LksRT6.RFQ3AA8
            public final void eszJ2B0a(int i10) {
                ChatSelectContactsSendActivity.xDFeab8G(this.eszJ2B0a, i10);
            }
        });
        tEbMphw().gmzPK.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.chat.activity.MHwrO
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatSelectContactsSendActivity.qfNLGfG(this.njNibPNp, view);
            }
        });
        tEbMphw().xINpNt2d.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.chat.activity.DuA2vx
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatSelectContactsSendActivity.iKLSkMU1(this.njNibPNp, view);
            }
        });
    }

    public static final void iKLSkMU1(ChatSelectContactsSendActivity chatSelectContactsSendActivity, View view) {
        p217h2.BgOcqi sendContactBean;
        if (com.paytm.android.chat.utils.JmXmcSi.eszJ2B0a()) {
            Intent intent = new Intent(chatSelectContactsSendActivity, (Class<?>) ChatSearchSendContactsActivity.class);
            int size = chatSelectContactsSendActivity.selectedList.size();
            String str = "";
            for (int i10 = 0; i10 < size; i10++) {
                p217h2.QLaNltKD qLaNltKD = (p217h2.QLaNltKD) chatSelectContactsSendActivity.selectedList.get(i10);
                str = str + ((qLaNltKD == null || (sendContactBean = qLaNltKD.getSendContactBean()) == null) ? null : sendContactBean.getContactId()) + ",";
            }
            intent.putExtra("TO_BE_SELECTED", str);
            com.paytm.android.chat.utils.RNKsLmd.aXYSYCVY().eLbhX59K(chatSelectContactsSendActivity.selectList);
            chatSelectContactsSendActivity.startActivityForResult(intent, 0);
        }
    }

    private final void jac3rpKK() {
        androidx.lifecycle.IMpOqqn.eszJ2B0a(this).zDWsfFRp(new AAnYcst(null));
    }

    public static final void jjhZYMmG(ChatSelectContactsSendActivity chatSelectContactsSendActivity, p217h2.QLaNltKD qLaNltKD) {
        chatSelectContactsSendActivity.selectedList.add(0, qLaNltKD);
        p156f2.LksRT6 lksRT6 = chatSelectContactsSendActivity.selectContactsAdapter;
        if (lksRT6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectContactsAdapter");
            lksRT6 = null;
        }
        lksRT6.zPJpxWz(chatSelectContactsSendActivity.selectedList);
        chatSelectContactsSendActivity.rIHX3();
    }

    private final void nhkrxQ() {
        p126e3.RFQ3AA8.zDWsfFRp(this, "share-contact-screen", new Function0() { // from class: com.paytm.android.chat.activity.UhFXwfhx
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatSelectContactsSendActivity.c7YX1WU9(this.njNibPNp);
            }
        }, new Function0() { // from class: com.paytm.android.chat.activity.OTtpwH
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatSelectContactsSendActivity.unpHX(this.njNibPNp);
            }
        }, null, 16, null);
    }

    public static final void qfNLGfG(ChatSelectContactsSendActivity chatSelectContactsSendActivity, View view) {
        if (!com.paytm.android.chat.utils.JmXmcSi.eszJ2B0a() || chatSelectContactsSendActivity.selectedList.size() == 0) {
            return;
        }
        Intent intent = new Intent(chatSelectContactsSendActivity, (Class<?>) SendOrAddContactsActivity.class);
        intent.putExtra("SELECTED_CONTACTS", AppUtilKt.sMxPLer().toJson(chatSelectContactsSendActivity.selectedList));
        chatSelectContactsSendActivity.startActivityForResult(intent, 1);
    }

    private final Unit rIHX3() {
        if (this.selectedList.size() == 0) {
            tEbMphw().vskcqLTQ.setVisibility(8);
            tEbMphw().i2VlO.setVisibility(8);
            tEbMphw().gmzPK.setVisibility(8);
        } else {
            tEbMphw().vskcqLTQ.setVisibility(0);
            tEbMphw().i2VlO.setVisibility(0);
            tEbMphw().gmzPK.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    private final void rNBr2J6() {
        ArrayList arrayList = new ArrayList();
        this.selectList = arrayList;
        p156f2.AAnYcst aAnYcst = this.allContactsAdapter;
        p156f2.LksRT6 lksRT6 = null;
        if (aAnYcst == null) {
            this.allContactsAdapter = new p156f2.AAnYcst(this, arrayList);
            RecyclerView recyclerView = tEbMphw().fdmP9GD;
            p156f2.AAnYcst aAnYcst2 = this.allContactsAdapter;
            if (aAnYcst2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("allContactsAdapter");
                aAnYcst2 = null;
            }
            recyclerView.setAdapter(aAnYcst2);
        } else {
            if (aAnYcst == null) {
                Intrinsics.throwUninitializedPropertyAccessException("allContactsAdapter");
                aAnYcst = null;
            }
            aAnYcst.notifyDataSetChanged();
        }
        ArrayList arrayList2 = new ArrayList();
        this.selectedList = arrayList2;
        p156f2.LksRT6 lksRT7 = this.selectContactsAdapter;
        if (lksRT7 != null) {
            if (lksRT7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectContactsAdapter");
            } else {
                lksRT6 = lksRT7;
            }
            lksRT6.notifyDataSetChanged();
            return;
        }
        this.selectContactsAdapter = new p156f2.LksRT6(this, arrayList2);
        RecyclerView recyclerView2 = tEbMphw().vskcqLTQ;
        p156f2.LksRT6 lksRT8 = this.selectContactsAdapter;
        if (lksRT8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectContactsAdapter");
        } else {
            lksRT6 = lksRT8;
        }
        recyclerView2.setAdapter(lksRT6);
    }

    public static final Unit unpHX(ChatSelectContactsSendActivity chatSelectContactsSendActivity) {
        Toast.makeText(chatSelectContactsSendActivity, chatSelectContactsSendActivity.getResources().getString(com.paytm.android.chat.LksRT6.chat_module_need_contact_permission), 0).show();
        return Unit.INSTANCE;
    }

    public static final void utI2b6(ChatSelectContactsSendActivity chatSelectContactsSendActivity, View view) {
        chatSelectContactsSendActivity.finish();
    }

    public static final void xDFeab8G(ChatSelectContactsSendActivity chatSelectContactsSendActivity, int i10) {
        p156f2.AAnYcst aAnYcst;
        p217h2.BgOcqi sendContactBean;
        p217h2.QLaNltKD qLaNltKD = (p217h2.QLaNltKD) chatSelectContactsSendActivity.selectedList.get(i10);
        int size = chatSelectContactsSendActivity.selectList.size();
        int i11 = 0;
        while (true) {
            aAnYcst = null;
            contactPhone = null;
            String contactPhone = null;
            if (i11 >= size) {
                break;
            }
            if (qLaNltKD != null && (sendContactBean = qLaNltKD.getSendContactBean()) != null) {
                contactPhone = sendContactBean.getContactPhone();
            }
            if (Intrinsics.areEqual(contactPhone, ((p217h2.QLaNltKD) chatSelectContactsSendActivity.selectList.get(i11)).getSendContactBean().getContactPhone())) {
                ((p217h2.QLaNltKD) chatSelectContactsSendActivity.selectList.get(i11)).setSelect(false);
            }
            i11++;
        }
        chatSelectContactsSendActivity.selectedList.remove(i10);
        p156f2.LksRT6 lksRT6 = chatSelectContactsSendActivity.selectContactsAdapter;
        if (lksRT6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectContactsAdapter");
            lksRT6 = null;
        }
        lksRT6.zPJpxWz(chatSelectContactsSendActivity.selectedList);
        p156f2.AAnYcst aAnYcst2 = chatSelectContactsSendActivity.allContactsAdapter;
        if (aAnYcst2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("allContactsAdapter");
        } else {
            aAnYcst = aAnYcst2;
        }
        aAnYcst.uTIfLNK0(chatSelectContactsSendActivity.selectList);
        chatSelectContactsSendActivity.rIHX3();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        p217h2.BgOcqi sendContactBean;
        p217h2.BgOcqi sendContactBean2;
        super.onActivityResult(requestCode, resultCode, data);
        boolean z10 = true;
        if (requestCode == 1 && resultCode == -1) {
            setResult(-1, data);
            finish();
        }
        if (resultCode == -1 && requestCode == 0) {
            p156f2.LksRT6 lksRT6 = null;
            p217h2.QLaNltKD qLaNltKD = data != null ? (p217h2.QLaNltKD) data.getSerializableExtra("RESULT_VALUE") : null;
            int size = this.selectList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (qLaNltKD != null && Intrinsics.areEqual(((p217h2.QLaNltKD) this.selectList.get(i10)).getSendContactBean().getContactPhone(), qLaNltKD.getSendContactBean().getContactPhone())) {
                    ((p217h2.QLaNltKD) this.selectList.get(i10)).setSelect(true);
                }
            }
            int size2 = this.selectedList.size();
            for (int i11 = 0; i11 < size2; i11++) {
                p217h2.QLaNltKD qLaNltKD2 = (p217h2.QLaNltKD) this.selectedList.get(i11);
                if (Intrinsics.areEqual((qLaNltKD2 == null || (sendContactBean2 = qLaNltKD2.getSendContactBean()) == null) ? null : sendContactBean2.getContactPhone(), (qLaNltKD == null || (sendContactBean = qLaNltKD.getSendContactBean()) == null) ? null : sendContactBean.getContactPhone())) {
                    z10 = false;
                }
            }
            if (z10) {
                this.selectedList.add(0, qLaNltKD);
            }
            p156f2.AAnYcst aAnYcst = this.allContactsAdapter;
            if (aAnYcst == null) {
                Intrinsics.throwUninitializedPropertyAccessException("allContactsAdapter");
                aAnYcst = null;
            }
            aAnYcst.uTIfLNK0(this.selectList);
            p156f2.LksRT6 lksRT7 = this.selectContactsAdapter;
            if (lksRT7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectContactsAdapter");
            } else {
                lksRT6 = lksRT7;
            }
            lksRT6.zPJpxWz(this.selectedList);
            rIHX3();
        }
    }

    @Override // com.paytm.android.chat.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(tEbMphw().getRoot());
        N2.MY3jR.eszJ2B0a().mTWLV(this);
        z4RQA(tsE7SX());
        dUMDR3();
        rNBr2J6();
        gWHlGdCk();
        jac3rpKK();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        nhkrxQ();
    }

    public final M2.N1vNRFSd tEbMphw() {
        return (M2.N1vNRFSd) this.binding.getValue();
    }

    public final com.paytm.android.chat.managers.syncing.MY3jR tsE7SX() {
        com.paytm.android.chat.managers.syncing.MY3jR mY3jR = this.syncManager;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("syncManager");
        return null;
    }

    public final com.paytm.android.chat.contact.GU39Hcg vzUOf() {
        com.paytm.android.chat.contact.GU39Hcg gU39Hcg = this.contactsManager;
        if (gU39Hcg != null) {
            return gU39Hcg;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contactsManager");
        return null;
    }
}
