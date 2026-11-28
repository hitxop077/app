package com.paytm.android.chat.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.chat.base.BaseActivity;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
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
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u0019\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0018\u0010\u0003J)\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u001b\u0010)\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R&\u00102\u001a\u0012\u0012\u0004\u0012\u00020.0-j\b\u0012\u0004\u0012\u00020.`/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u001c\u00106\u001a\b\u0012\u0004\u0012\u00020.038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\"\u0010B\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010J\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010R\u001a\u00020K8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0014\u0010U\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bS\u0010T¨\u0006V"}, d2 = {"Lcom/paytm/android/chat/activity/ChatSearchSendContactsActivity;", "Lcom/paytm/android/chat/base/BaseActivity;", "<init>", "()V", "", "j22Ow9vN", "jac3rpKK", "dUMDR3", "rNBr2J6", "", p497q7.SFMiYa.INTENT_QUERY, "fUgw8K", "(Ljava/lang/String;)V", "", "hasFocus", "fuOP47Cb", "(Z)V", "iKLSkMU1", "t6vEnjR", "tsE7SX", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lf2/AAnYcst;", "gmzPK", "Lf2/AAnYcst;", "allContactsAdapter", "LM2/LNd998w;", "zYD7SXW6", "Lkotlin/Lazy;", "jjhZYMmG", "()LM2/LNd998w;", "binding", "xINpNt2d", "Ljava/lang/String;", "selectedStr", "Ljava/util/ArrayList;", "Lh2/QLaNltKD;", "Lkotlin/collections/ArrayList;", "fdmP9GD", "Ljava/util/ArrayList;", "selectContacts", "", "vskcqLTQ", "Ljava/util/List;", "selectedList", "Lf2/LksRT6;", "pz7TsV", "Lf2/LksRT6;", "selectContactsAdapter", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "dNE3s", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "qfNLGfG", "()Lcom/paytm/android/chat/managers/syncing/MY3jR;", "setSyncManager", "(Lcom/paytm/android/chat/managers/syncing/MY3jR;)V", "syncManager", "Lcom/paytm/android/chat/contact/GU39Hcg;", "i2VlO", "Lcom/paytm/android/chat/contact/GU39Hcg;", "xDFeab8G", "()Lcom/paytm/android/chat/contact/GU39Hcg;", "setContactsManager", "(Lcom/paytm/android/chat/contact/GU39Hcg;)V", "contactsManager", "LR2/N1vNRFSd;", "zigsCJW", "LR2/N1vNRFSd;", "gWHlGdCk", "()LR2/N1vNRFSd;", "setAnalyticsManager", "(LR2/N1vNRFSd;)V", "analyticsManager", "rpQQ1bZ", "()Lkotlin/Unit;", "isShowSelectedRv", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatSearchSendContactsActivity extends BaseActivity {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public com.paytm.android.chat.managers.syncing.MY3jR syncManager;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public ArrayList selectContacts;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public p156f2.AAnYcst allContactsAdapter;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public com.paytm.android.chat.contact.GU39Hcg contactsManager;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public p156f2.LksRT6 selectContactsAdapter;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String selectedStr;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public R2.N1vNRFSd analyticsManager;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Lazy binding = p341l3.LNd998w.aXYSYCVY(this, MY3jR.INSTANCE);

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public List selectedList = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ChatSearchSendContactsActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(ChatSearchSendContactsActivity chatSearchSendContactsActivity, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = chatSearchSendContactsActivity;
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
                ArrayList arrayList = this.this$0.selectContacts;
                ArrayList arrayList2 = null;
                if (arrayList == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectContacts");
                    arrayList = null;
                }
                if (arrayList.isEmpty()) {
                    ArrayList arrayList3 = this.this$0.selectContacts;
                    if (arrayList3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("selectContacts");
                        arrayList3 = null;
                    }
                    arrayList3.addAll(w7Cnq5.eLbhX59K());
                }
                ArrayList arrayList4 = this.this$0.selectContacts;
                if (arrayList4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectContacts");
                    arrayList4 = null;
                }
                if (arrayList4.size() > 0) {
                    this.this$0.jjhZYMmG().vskcqLTQ.gmzPK.setVisibility(8);
                    p156f2.AAnYcst aAnYcst = this.this$0.allContactsAdapter;
                    if (aAnYcst == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("allContactsAdapter");
                        aAnYcst = null;
                    }
                    ArrayList arrayList5 = this.this$0.selectContacts;
                    if (arrayList5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("selectContacts");
                    } else {
                        arrayList2 = arrayList5;
                    }
                    aAnYcst.uTIfLNK0(arrayList2);
                } else {
                    this.this$0.jjhZYMmG().vskcqLTQ.gmzPK.setVisibility(0);
                }
                return Unit.INSTANCE;
            }
        }

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatSearchSendContactsActivity.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWAXYSYCVY = com.paytm.android.chat.utils.AliKj1I.aXYSYCVY(ChatSearchSendContactsActivity.this.xDFeab8G().aXYSYCVY(com.paytm.android.chat.contact.HicDZW.GET_ALL_CONTACTS), ChatSearchSendContactsActivity.this.getLifecycle(), null, 2, null);
                MY3jR mY3jR = new MY3jR(ChatSearchSendContactsActivity.this, null);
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
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ String $query;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(String str, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$query = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatSearchSendContactsActivity.this.new LNd998w(this.$query, continuation);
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
            ChatSearchSendContactsActivity.this.fUgw8K(this.$query);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1, M2.LNd998w.class, "inflate", "inflate(Landroid/view/LayoutInflater;)Lcom/paytm/android/chat/databinding/ChatActivitySearchSendContactsBinding;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final M2.LNd998w invoke(LayoutInflater p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return M2.LNd998w.eLbhX59K(p10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements TextWatcher {
        public RFQ3AA8() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            Intrinsics.checkNotNullParameter(s10, "s");
            Editable text = ChatSearchSendContactsActivity.this.jjhZYMmG().zYD7SXW6.getText();
            if (text == null || text.length() == 0) {
                ImageView btnClearSearch = ChatSearchSendContactsActivity.this.jjhZYMmG().vo5p9AUA;
                Intrinsics.checkNotNullExpressionValue(btnClearSearch, "btnClearSearch");
                com.paytm.android.chat.Bv3FS.eTQUrp(btnClearSearch, false);
                ChatSearchSendContactsActivity.this.jjhZYMmG().zigsCJW.setText(ChatSearchSendContactsActivity.this.getString(com.paytm.android.chat.LksRT6.chat_all_contacts));
            } else {
                ImageView btnClearSearch2 = ChatSearchSendContactsActivity.this.jjhZYMmG().vo5p9AUA;
                Intrinsics.checkNotNullExpressionValue(btnClearSearch2, "btnClearSearch");
                com.paytm.android.chat.Bv3FS.eTQUrp(btnClearSearch2, true);
                ChatSearchSendContactsActivity.this.jjhZYMmG().zigsCJW.setText(ChatSearchSendContactsActivity.this.getString(com.paytm.android.chat.LksRT6.chat_search_results_from_contacts));
            }
            ChatSearchSendContactsActivity.this.fUgw8K(s10.toString());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s10, int i10, int i11, int i12) {
            Intrinsics.checkNotNullParameter(s10, "s");
        }
    }

    public static final androidx.core.view.HTDmd e6J7pX(View view, androidx.core.view.HTDmd insets) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(insets, "insets");
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), insets.osx7Pl0E(androidx.core.view.HTDmd.VI3TfJlk.eLbhX59K()).zDWsfFRp);
        return insets;
    }

    private final void iKLSkMU1() {
        p156f2.AAnYcst aAnYcst = this.allContactsAdapter;
        p156f2.LksRT6 lksRT6 = null;
        if (aAnYcst == null) {
            ArrayList arrayList = this.selectContacts;
            if (arrayList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectContacts");
                arrayList = null;
            }
            this.allContactsAdapter = new p156f2.AAnYcst(this, arrayList);
            RecyclerView recyclerView = jjhZYMmG().pz7TsV;
            p156f2.AAnYcst aAnYcst2 = this.allContactsAdapter;
            if (aAnYcst2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("allContactsAdapter");
                aAnYcst2 = null;
            }
            recyclerView.setAdapter(aAnYcst2);
            p156f2.AAnYcst aAnYcst3 = this.allContactsAdapter;
            if (aAnYcst3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("allContactsAdapter");
                aAnYcst3 = null;
            }
            aAnYcst3.jAM6dcNA(this.selectedStr);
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
        RecyclerView recyclerView2 = jjhZYMmG().i2VlO;
        p156f2.LksRT6 lksRT8 = this.selectContactsAdapter;
        if (lksRT8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectContactsAdapter");
        } else {
            lksRT6 = lksRT8;
        }
        recyclerView2.setAdapter(lksRT6);
    }

    private final void j22Ow9vN() {
        tsE7SX();
        String string = jjhZYMmG().zYD7SXW6.getText().toString();
        if (StringsKt.isBlank(string)) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new LNd998w(string, null), 3, null);
    }

    public static final void lMYBjm1Z(ChatSearchSendContactsActivity chatSearchSendContactsActivity, View view) {
        if (!com.paytm.android.chat.utils.JmXmcSi.eszJ2B0a() || chatSearchSendContactsActivity.selectedList.size() == 0) {
            return;
        }
        Intent intent = new Intent(chatSearchSendContactsActivity, (Class<?>) SendOrAddContactsActivity.class);
        intent.putExtra("SELECTED_CONTACTS", AppUtilKt.sMxPLer().toJson(chatSearchSendContactsActivity.selectedList));
        chatSearchSendContactsActivity.startActivityForResult(intent, 1);
    }

    public static final void pJRO5(ChatSearchSendContactsActivity chatSearchSendContactsActivity, int i10) {
        p217h2.QLaNltKD qLaNltKD = (p217h2.QLaNltKD) chatSearchSendContactsActivity.selectedList.get(i10);
        ArrayList arrayList = chatSearchSendContactsActivity.selectContacts;
        ArrayList arrayList2 = null;
        if (arrayList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectContacts");
            arrayList = null;
        }
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            String contactPhone = qLaNltKD.getSendContactBean().getContactPhone();
            ArrayList arrayList3 = chatSearchSendContactsActivity.selectContacts;
            if (arrayList3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectContacts");
                arrayList3 = null;
            }
            if (Intrinsics.areEqual(contactPhone, ((p217h2.QLaNltKD) arrayList3.get(i11)).getSendContactBean().getContactPhone())) {
                ArrayList arrayList4 = chatSearchSendContactsActivity.selectContacts;
                if (arrayList4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectContacts");
                    arrayList4 = null;
                }
                ((p217h2.QLaNltKD) arrayList4.get(i11)).setSelect(false);
            }
        }
        chatSearchSendContactsActivity.selectedList.remove(i10);
        p156f2.LksRT6 lksRT6 = chatSearchSendContactsActivity.selectContactsAdapter;
        if (lksRT6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectContactsAdapter");
            lksRT6 = null;
        }
        lksRT6.zPJpxWz(chatSearchSendContactsActivity.selectedList);
        p156f2.AAnYcst aAnYcst = chatSearchSendContactsActivity.allContactsAdapter;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("allContactsAdapter");
            aAnYcst = null;
        }
        ArrayList arrayList5 = chatSearchSendContactsActivity.selectContacts;
        if (arrayList5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectContacts");
        } else {
            arrayList2 = arrayList5;
        }
        aAnYcst.uTIfLNK0(arrayList2);
        chatSearchSendContactsActivity.rpQQ1bZ();
    }

    public static final void pLwVUFgf(ChatSearchSendContactsActivity chatSearchSendContactsActivity, p217h2.QLaNltKD qLaNltKD) {
        chatSearchSendContactsActivity.gWHlGdCk().rjljd6i("contact-screen P2P chat", R2.W7Cnq5.SEARCH_RESULT_CLICK, chatSearchSendContactsActivity.jjhZYMmG().zYD7SXW6.getText().toString(), String.valueOf(chatSearchSendContactsActivity.jjhZYMmG().zYD7SXW6.getText().toString().length()));
        List list = chatSearchSendContactsActivity.selectedList;
        Intrinsics.checkNotNull(qLaNltKD);
        list.add(0, qLaNltKD);
        p156f2.LksRT6 lksRT6 = chatSearchSendContactsActivity.selectContactsAdapter;
        if (lksRT6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectContactsAdapter");
            lksRT6 = null;
        }
        lksRT6.zPJpxWz(chatSearchSendContactsActivity.selectedList);
        chatSearchSendContactsActivity.rpQQ1bZ();
    }

    public static final void rIHX3(ChatSearchSendContactsActivity chatSearchSendContactsActivity, View view) {
        chatSearchSendContactsActivity.jjhZYMmG().zYD7SXW6.setText((CharSequence) null);
    }

    public static final void rVVCuD(ChatSearchSendContactsActivity chatSearchSendContactsActivity, View view) {
        chatSearchSendContactsActivity.finish();
    }

    private final void t6vEnjR() {
        jjhZYMmG().pz7TsV.setLayoutManager(new LinearLayoutManager(this));
        jjhZYMmG().i2VlO.setLayoutManager(new LinearLayoutManager(this, 0, false));
        ArrayList arrayList = new ArrayList();
        this.selectedList = arrayList;
        p156f2.LksRT6 lksRT6 = this.selectContactsAdapter;
        p156f2.LksRT6 lksRT7 = null;
        if (lksRT6 != null) {
            if (lksRT6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectContactsAdapter");
                lksRT6 = null;
            }
            lksRT6.notifyDataSetChanged();
            return;
        }
        this.selectContactsAdapter = new p156f2.LksRT6(this, arrayList);
        RecyclerView recyclerView = jjhZYMmG().i2VlO;
        p156f2.LksRT6 lksRT8 = this.selectContactsAdapter;
        if (lksRT8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectContactsAdapter");
        } else {
            lksRT7 = lksRT8;
        }
        recyclerView.setAdapter(lksRT7);
    }

    public static final Unit tEbMphw(ChatSearchSendContactsActivity chatSearchSendContactsActivity) {
        chatSearchSendContactsActivity.j22Ow9vN();
        return Unit.INSTANCE;
    }

    private final void tsE7SX() {
        androidx.lifecycle.IMpOqqn.eszJ2B0a(this).zDWsfFRp(new AAnYcst(null));
    }

    public static final void utI2b6(ChatSearchSendContactsActivity chatSearchSendContactsActivity, View view, boolean z10) {
        chatSearchSendContactsActivity.fuOP47Cb(z10);
    }

    public static final Unit vzUOf(ChatSearchSendContactsActivity chatSearchSendContactsActivity) {
        Toast.makeText(chatSearchSendContactsActivity, chatSearchSendContactsActivity.getResources().getString(com.paytm.android.chat.LksRT6.chat_module_need_contact_permission), 0).show();
        return Unit.INSTANCE;
    }

    public final void dUMDR3() {
        jjhZYMmG().zYD7SXW6.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.paytm.android.chat.activity.F2eIDhA8
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                ChatSearchSendContactsActivity.utI2b6(this.njNibPNp, view, z10);
            }
        });
        jjhZYMmG().zYD7SXW6.addTextChangedListener(new RFQ3AA8());
        jjhZYMmG().vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.chat.activity.CadWAic
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatSearchSendContactsActivity.rIHX3(this.njNibPNp, view);
            }
        });
        jjhZYMmG().bBHqyf.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.chat.activity.MkXy0K3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatSearchSendContactsActivity.rVVCuD(this.njNibPNp, view);
            }
        });
        p156f2.AAnYcst aAnYcst = this.allContactsAdapter;
        p156f2.LksRT6 lksRT6 = null;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("allContactsAdapter");
            aAnYcst = null;
        }
        aAnYcst.mTWLV(new f2.AAnYcst.RFQ3AA8() { // from class: com.paytm.android.chat.activity.B7jyquGm
            @Override // f2.AAnYcst.RFQ3AA8
            public final void eszJ2B0a(p217h2.QLaNltKD qLaNltKD) {
                ChatSearchSendContactsActivity.pLwVUFgf(this.eszJ2B0a, qLaNltKD);
            }
        });
        jjhZYMmG().gmzPK.setOnClickListener(new View.OnClickListener() { // from class: com.paytm.android.chat.activity.IGWlX
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatSearchSendContactsActivity.lMYBjm1Z(this.njNibPNp, view);
            }
        });
        p156f2.LksRT6 lksRT7 = this.selectContactsAdapter;
        if (lksRT7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectContactsAdapter");
        } else {
            lksRT6 = lksRT7;
        }
        lksRT6.qLLw0g(new f2.LksRT6.RFQ3AA8() { // from class: com.paytm.android.chat.activity.Wl27nX2
            @Override // f2.LksRT6.RFQ3AA8
            public final void eszJ2B0a(int i10) {
                ChatSearchSendContactsActivity.pJRO5(this.eszJ2B0a, i10);
            }
        });
    }

    public final void fUgw8K(String query) {
        p156f2.AAnYcst aAnYcst = null;
        if (query == null || query.length() == 0) {
            if (this.allContactsAdapter != null) {
                ArrayList arrayList = this.selectContacts;
                if (arrayList == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectContacts");
                    arrayList = null;
                }
                if (arrayList.size() > 0) {
                    jjhZYMmG().vskcqLTQ.gmzPK.setVisibility(8);
                } else {
                    jjhZYMmG().vskcqLTQ.gmzPK.setVisibility(0);
                }
                p156f2.AAnYcst aAnYcst2 = this.allContactsAdapter;
                if (aAnYcst2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("allContactsAdapter");
                    aAnYcst2 = null;
                }
                ArrayList arrayList2 = this.selectContacts;
                if (arrayList2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selectContacts");
                    arrayList2 = null;
                }
                aAnYcst2.uTIfLNK0(arrayList2);
                p156f2.AAnYcst aAnYcst3 = this.allContactsAdapter;
                if (aAnYcst3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("allContactsAdapter");
                } else {
                    aAnYcst = aAnYcst3;
                }
                aAnYcst.rJCQt16("");
                return;
            }
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = this.selectContacts;
        if (arrayList4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectContacts");
            arrayList4 = null;
        }
        int size = arrayList4.size();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList arrayList5 = this.selectContacts;
            if (arrayList5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectContacts");
                arrayList5 = null;
            }
            String contactName = ((p217h2.QLaNltKD) arrayList5.get(i10)).getSendContactBean().getContactName();
            if (contactName != null && !Intrinsics.areEqual("", contactName)) {
                Locale locale = Locale.ROOT;
                String lowerCase = contactName.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String lowerCase2 = jjhZYMmG().zYD7SXW6.getText().toString().toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) lowerCase2, false, 2, (Object) null)) {
                    ArrayList arrayList6 = this.selectContacts;
                    if (arrayList6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("selectContacts");
                        arrayList6 = null;
                    }
                    Object obj = arrayList6.get(i10);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    arrayList3.add(obj);
                }
            }
        }
        if (arrayList3.size() > 0) {
            jjhZYMmG().vskcqLTQ.gmzPK.setVisibility(8);
        } else {
            jjhZYMmG().vskcqLTQ.gmzPK.setVisibility(0);
        }
        p156f2.AAnYcst aAnYcst4 = this.allContactsAdapter;
        if (aAnYcst4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("allContactsAdapter");
            aAnYcst4 = null;
        }
        aAnYcst4.uTIfLNK0(arrayList3);
        p156f2.AAnYcst aAnYcst5 = this.allContactsAdapter;
        if (aAnYcst5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("allContactsAdapter");
        } else {
            aAnYcst = aAnYcst5;
        }
        aAnYcst.rJCQt16(jjhZYMmG().zYD7SXW6.getText().toString());
    }

    public final void fuOP47Cb(boolean hasFocus) {
        if (hasFocus) {
            rNBr2J6();
        } else {
            p403n3.MY3jR.eszJ2B0a(jjhZYMmG().pz7TsV);
            jjhZYMmG().zYD7SXW6.setText("");
        }
    }

    public final R2.N1vNRFSd gWHlGdCk() {
        R2.N1vNRFSd n1vNRFSd = this.analyticsManager;
        if (n1vNRFSd != null) {
            return n1vNRFSd;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsManager");
        return null;
    }

    public final void jac3rpKK() {
        p126e3.RFQ3AA8.zDWsfFRp(this, "share-contact-screen", new Function0() { // from class: com.paytm.android.chat.activity.C7hy1o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatSearchSendContactsActivity.tEbMphw(this.njNibPNp);
            }
        }, new Function0() { // from class: com.paytm.android.chat.activity.MNBnd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatSearchSendContactsActivity.vzUOf(this.njNibPNp);
            }
        }, null, 16, null);
    }

    public final M2.LNd998w jjhZYMmG() {
        return (M2.LNd998w) this.binding.getValue();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == -1) {
            setResult(-1, data);
            finish();
        }
    }

    @Override // com.paytm.android.chat.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Uc.AAnYcst.oZ7qYn(this, Uc.MY3jR.PAYTM_LIGHT);
        setContentView(jjhZYMmG().getRoot());
        N2.MY3jR.eszJ2B0a().sMxPLer(this);
        z4RQA(qfNLGfG());
        this.selectContacts = new ArrayList();
        this.selectedStr = getIntent().getStringExtra("TO_BE_SELECTED");
        List listEszJ2B0a = com.paytm.android.chat.utils.RNKsLmd.aXYSYCVY().eszJ2B0a();
        if (listEszJ2B0a != null && listEszJ2B0a.size() > 0) {
            ArrayList arrayList = this.selectContacts;
            if (arrayList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectContacts");
                arrayList = null;
            }
            arrayList.addAll(listEszJ2B0a);
        }
        t6vEnjR();
        iKLSkMU1();
        dUMDR3();
        tsE7SX();
        androidx.core.view.B7egvu.oG3PNj(jjhZYMmG().getRoot(), new androidx.core.view.RNKsLmd() { // from class: com.paytm.android.chat.activity.XaeRKn
            @Override // androidx.core.view.RNKsLmd
            public final androidx.core.view.HTDmd onApplyWindowInsets(View view, androidx.core.view.HTDmd hTDmd) {
                return ChatSearchSendContactsActivity.e6J7pX(view, hTDmd);
            }
        });
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        if (p497q7.VX4rr.eLbhX59K(this)) {
            j22Ow9vN();
        } else {
            jac3rpKK();
        }
    }

    public final com.paytm.android.chat.managers.syncing.MY3jR qfNLGfG() {
        com.paytm.android.chat.managers.syncing.MY3jR mY3jR = this.syncManager;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("syncManager");
        return null;
    }

    public final void rNBr2J6() {
        gWHlGdCk().rjljd6i("contact-screen P2P chat", R2.W7Cnq5.SEARCH_ICON_CLICK, new String[0]);
    }

    public final Unit rpQQ1bZ() {
        if (this.selectedList.isEmpty()) {
            jjhZYMmG().i2VlO.setVisibility(8);
            jjhZYMmG().xnFvJEz.setVisibility(8);
            jjhZYMmG().gmzPK.setVisibility(8);
        } else {
            jjhZYMmG().i2VlO.setVisibility(0);
            jjhZYMmG().xnFvJEz.setVisibility(0);
            jjhZYMmG().gmzPK.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    public final com.paytm.android.chat.contact.GU39Hcg xDFeab8G() {
        com.paytm.android.chat.contact.GU39Hcg gU39Hcg = this.contactsManager;
        if (gU39Hcg != null) {
            return gU39Hcg;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contactsManager");
        return null;
    }
}
