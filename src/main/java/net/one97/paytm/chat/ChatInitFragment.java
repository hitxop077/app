package net.one97.paytm.chat;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.IMpOqqn;
import androidx.viewpager.widget.ViewPager;
import com.paytm.utility.RoboTextView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.R;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.landingpage.activity.AJRMainActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0004\n\u0002\b\u0005*\u0002AE\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u001d\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0003J\r\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u0003J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010\u0003J\u000f\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0003J\u000f\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010\u0003J\u000f\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010\u0003R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00104\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00106\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u0018\u00109\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010@\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006I"}, d2 = {"Lnet/one97/paytm/chat/ChatInitFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/content/Context;", "context", "", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onResume", "onPause", "Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;", "sharedPrefs", "awwDYus", "(Landroid/content/Context;Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;)V", "onDetach", "kizXFy", "", "tGEOvI2", "()Z", "ncaY0ovd", "oXxpXY", "sxFvHXY", "zQo6G", "wPmIc", "dxmdhl6", "yhZm6", "oBgel", "zECWbFJ", "Lsd/HicDZW;", "njNibPNp", "Lsd/HicDZW;", "chatFragment", "Landroid/widget/ImageView;", "vo5p9AUA", "Landroid/widget/ImageView;", "btnBack", "Lcom/paytm/utility/RoboTextView;", "gmzPK", "Lcom/paytm/utility/RoboTextView;", "btnLogin", "zYD7SXW6", "Landroid/view/ViewGroup;", "layoutLogin", "xINpNt2d", "chat_container", "fdmP9GD", "Landroid/view/View;", "rootView", "Landroid/view/ViewStub;", "vskcqLTQ", "Landroid/view/ViewStub;", "viewStub", "pz7TsV", "Z", "isFirstDraw", "net/one97/paytm/chat/ChatInitFragment$MY3jR", "dNE3s", "Lnet/one97/paytm/chat/ChatInitFragment$MY3jR;", "pageChangeListener", "net/one97/paytm/chat/ChatInitFragment$mAppLoginStateReceiver$1", "i2VlO", "Lnet/one97/paytm/chat/ChatInitFragment$mAppLoginStateReceiver$1;", "mAppLoginStateReceiver", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatInitFragment extends Fragment {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public View rootView;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public RoboTextView btnLogin;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public p562sd.HicDZW chatFragment;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public ImageView btnBack;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public ViewStub viewStub;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public ViewGroup chat_container;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public ViewGroup layoutLogin;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean isFirstDraw = true;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final MY3jR pageChangeListener = new MY3jR();

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final ChatInitFragment$mAppLoginStateReceiver$1 mAppLoginStateReceiver = new BroadcastReceiver() { // from class: net.one97.paytm.chat.ChatInitFragment$mAppLoginStateReceiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            if (Intrinsics.areEqual("action_update_login_status", intent.getAction())) {
                if (!p497q7.LNd998w.iQPti(context) || TextUtils.isEmpty(p497q7.LNd998w.gOqrBax(this.eszJ2B0a.getActivity()))) {
                    this.eszJ2B0a.zQo6G();
                    this.eszJ2B0a.yhZm6();
                } else {
                    this.eszJ2B0a.ncaY0ovd();
                    this.eszJ2B0a.zQo6G();
                }
            }
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = ChatInitFragment.this.new AAnYcst(continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM429constructorimpl;
            String strGOqrBax;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ChatInitFragment chatInitFragment = ChatInitFragment.this;
            try {
                Result.Companion companion = Result.INSTANCE;
                if (p497q7.LNd998w.iQPti(chatInitFragment.getActivity()) && (strGOqrBax = p497q7.LNd998w.gOqrBax(chatInitFragment.getActivity())) != null && strGOqrBax.length() != 0) {
                    N2.MY3jR.eszJ2B0a().eTQUrp().uYRSwDm("ChatHome");
                }
                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Result.m432exceptionOrNullimpl(objM429constructorimpl);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void eKMa02P(ChatInitFragment chatInitFragment, View view) {
        chatInitFragment.startActivity(new Intent(chatInitFragment.requireContext(), (Class<?>) AJRAuthActivity.class));
        chatInitFragment.zECWbFJ();
    }

    public static final void nZA6mbkU(ChatInitFragment chatInitFragment, View view) {
        FragmentActivity activity = chatInitFragment.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    public final void awwDYus(Context context, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPrefs) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharedPrefs, "sharedPrefs");
        ChatCommunicatorImpl chatCommunicatorImplELbhX59K = ChatCommunicatorImpl.INSTANCE.eLbhX59K();
        if (chatCommunicatorImplELbhX59K != null) {
            chatCommunicatorImplELbhX59K.pIeOLUO0();
        }
        String strUeK9oLv = p497q7.Lx1jI.ueK9oLv(context);
        if (strUeK9oLv == null || strUeK9oLv.length() == 0) {
            strUeK9oLv = p497q7.LNd998w.fk0tr(context);
        }
        String strGOqrBax = p497q7.LNd998w.gOqrBax(context);
        try {
            Intrinsics.checkNotNull(strGOqrBax);
            sharedPrefs.dUI84("pf_id", Long.parseLong(strGOqrBax));
        } catch (NumberFormatException | Exception unused) {
        }
        sharedPrefs.rjljd6i(strUeK9oLv);
        sharedPrefs.bsO5Vo("self_profile_mobile_number", p497q7.LNd998w.fk0tr(context));
        sharedPrefs.uTIfLNK0(p497q7.Lx1jI.pRC4y(context));
    }

    public final void dxmdhl6() {
        ncaY0ovd();
        ViewGroup viewGroup = this.chat_container;
        if (viewGroup != null) {
            com.paytm.android.chat.fragment.Gyx10a gyx10aAXYSYCVY = com.paytm.android.chat.fragment.Gyx10a.INSTANCE.aXYSYCVY(false);
            this.chatFragment = gyx10aAXYSYCVY;
            if (gyx10aAXYSYCVY != null) {
                Bundle arguments = gyx10aAXYSYCVY.getArguments();
                if (arguments == null) {
                    arguments = new Bundle();
                }
                arguments.putBoolean("is_fragment_flow", true);
                gyx10aAXYSYCVY.setArguments(arguments);
                getChildFragmentManager().rtsRj().n84TFkA9(viewGroup.getId(), gyx10aAXYSYCVY, "chat").qLLw0g();
            }
        }
    }

    public final void kizXFy() {
        if (this.isFirstDraw) {
            this.isFirstDraw = false;
            ViewStub viewStub = this.viewStub;
            View viewInflate = viewStub != null ? viewStub.inflate() : null;
            this.rootView = viewInflate;
            this.btnBack = viewInflate != null ? (ImageView) viewInflate.findViewById(R.id.btnBack) : null;
            View view = this.rootView;
            this.btnLogin = view != null ? (RoboTextView) view.findViewById(R.id.btnLogin) : null;
            View view2 = this.rootView;
            this.layoutLogin = view2 != null ? (ViewGroup) view2.findViewById(R.id.layoutLogin) : null;
            View view3 = this.rootView;
            this.chat_container = view3 != null ? (ViewGroup) view3.findViewById(R.id.chat_container) : null;
            zQo6G();
            RoboTextView roboTextView = this.btnLogin;
            if (roboTextView != null) {
                roboTextView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.chat.GU39Hcg
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        ChatInitFragment.eKMa02P(this.njNibPNp, view4);
                    }
                });
            }
            ImageView imageView = this.btnBack;
            if (imageView != null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.chat.HicDZW
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        ChatInitFragment.nZA6mbkU(this.njNibPNp, view4);
                    }
                });
            }
        }
    }

    public final void ncaY0ovd() {
        FragmentActivity activity = getActivity();
        if (activity == null || !p497q7.LNd998w.iQPti(getActivity()) || TextUtils.isEmpty(p497q7.LNd998w.gOqrBax(getActivity()))) {
            return;
        }
        ChatCommunicatorImpl.Companion companion = ChatCommunicatorImpl.INSTANCE;
        Application application = activity.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        companion.ivfTYNl(application);
        com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jRMK94T = N2.MY3jR.eszJ2B0a().mK94T();
        if (mY3jRMK94T.q1ORKN()) {
            return;
        }
        awwDYus(activity, mY3jRMK94T);
    }

    public final void oBgel() {
        HashMap map = new HashMap();
        map.put("event_category", "paytm-home-screen");
        map.put("event_action", "Paytm Home Swiped Left");
        map.put("event_label", String.valueOf(p497q7.LNd998w.iQPti(getActivity())));
        map.put("event_label2", "10.86.13 | android");
        net.one97.paytm.gtm.LNd998w.wzitIAJ8(map, "custom_event", false);
    }

    public final void oXxpXY() {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            FragmentActivity activity = getActivity();
            Unit unit = null;
            AJRMainActivity aJRMainActivity = activity instanceof AJRMainActivity ? (AJRMainActivity) activity : null;
            ViewPager viewPager = aJRMainActivity != null ? aJRMainActivity.jac3rpKK : null;
            if (viewPager != null) {
                viewPager.removeOnPageChangeListener(this.pageChangeListener);
            }
            if (viewPager != null) {
                viewPager.addOnPageChangeListener(this.pageChangeListener);
                unit = Unit.INSTANCE;
            }
            objM429constructorimpl = Result.m429constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Result.m432exceptionOrNullimpl(objM429constructorimpl);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        aedbszp.MY3jR.aXYSYCVY(context).eLbhX59K(this.mAppLoginStateReceiver, new IntentFilter("action_update_login_status"));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.init_chat_fragment_stub, container, false);
        this.viewStub = (ViewStub) viewInflate.findViewById(R.id.viewStub);
        viewInflate.setPadding(0, Ac.XbU7b.eszJ2B0a.eszJ2B0a(getContext(), false), 0, 0);
        oXxpXY();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        Context context = getContext();
        if (context != null) {
            aedbszp.MY3jR.aXYSYCVY(context).osx7Pl0E(this.mAppLoginStateReceiver);
        }
        super.onDetach();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        View view = getView();
        if (view != null) {
            p403n3.MY3jR.eszJ2B0a(view);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        isVisible();
        if (isVisible()) {
            kizXFy();
            wPmIc();
        }
    }

    public final void sxFvHXY() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new AAnYcst(null), 3, null);
    }

    public final boolean tGEOvI2() {
        p562sd.HicDZW hicDZW = this.chatFragment;
        if (hicDZW == null || !(hicDZW instanceof com.paytm.android.chat.fragment.Gyx10a)) {
            return true;
        }
        return ((com.paytm.android.chat.fragment.Gyx10a) hicDZW).hTBFqFPh();
    }

    public final void wPmIc() {
        ViewPager viewPager;
        ViewGroup viewGroup = this.chat_container;
        if (viewGroup != null) {
            Fragment fragmentYRhi0ouT = getChildFragmentManager().yRhi0ouT(viewGroup.getId());
            if ((fragmentYRhi0ouT == null || fragmentYRhi0ouT.isDetached() || !fragmentYRhi0ouT.isVisible()) && (getActivity() instanceof AJRMainActivity)) {
                FragmentActivity activity = getActivity();
                AJRMainActivity aJRMainActivity = activity instanceof AJRMainActivity ? (AJRMainActivity) activity : null;
                int currentItem = (aJRMainActivity == null || (viewPager = aJRMainActivity.jac3rpKK) == null) ? 0 : viewPager.getCurrentItem();
                View view = this.rootView;
                View viewFindViewById = view != null ? view.findViewById(R.id.txt_chat) : null;
                if (!p497q7.LNd998w.iQPti(getActivity()) || TextUtils.isEmpty(p497q7.LNd998w.gOqrBax(getActivity())) || currentItem == 0) {
                    if (viewFindViewById != null) {
                        com.paytm.android.chat.Bv3FS.nyeBEo(viewFindViewById);
                    }
                    ImageView imageView = this.btnBack;
                    if (imageView != null) {
                        com.paytm.android.chat.Bv3FS.nyeBEo(imageView);
                    }
                    yhZm6();
                    zQo6G();
                    return;
                }
                if (viewFindViewById != null) {
                    com.paytm.android.chat.Bv3FS.qLLw0g(viewFindViewById);
                }
                ImageView imageView2 = this.btnBack;
                if (imageView2 != null) {
                    com.paytm.android.chat.Bv3FS.qLLw0g(imageView2);
                }
                dxmdhl6();
                oBgel();
            }
        }
    }

    public final void yhZm6() {
        List listOG3PNj = getChildFragmentManager().oG3PNj();
        Intrinsics.checkNotNullExpressionValue(listOG3PNj, "getFragments(...)");
        if (listOG3PNj.size() > 0) {
            Iterator it2 = listOG3PNj.iterator();
            while (it2.hasNext()) {
                getChildFragmentManager().rtsRj().rtsRj((Fragment) it2.next()).qLLw0g();
            }
        }
    }

    public final void zECWbFJ() {
        HashMap map = new HashMap();
        map.put("event_category", "chat-home-screen");
        map.put("event_action", "Login CTA Click");
        net.one97.paytm.gtm.LNd998w.wzitIAJ8(map, "custom_event", false);
    }

    public final void zQo6G() {
        boolean zIQPti = p497q7.LNd998w.iQPti(getContext());
        ViewGroup viewGroup = this.chat_container;
        if (viewGroup != null) {
            viewGroup.setVisibility(zIQPti ? 0 : 8);
        }
        ViewGroup viewGroup2 = this.layoutLogin;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(zIQPti ? 8 : 0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements ViewPager.HicDZW {
        public MY3jR() {
        }

        @Override // androidx.viewpager.widget.ViewPager.HicDZW
        public void onPageSelected(int i10) {
            if (i10 == 1) {
                ChatInitFragment.this.sxFvHXY();
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.HicDZW
        public void onPageScrollStateChanged(int i10) {
        }

        @Override // androidx.viewpager.widget.ViewPager.HicDZW
        public void onPageScrolled(int i10, float f10, int i11) {
        }
    }
}
