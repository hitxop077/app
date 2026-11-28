package net.one97.paytm.coins.adapter;

import Mp.GU39Hcg;
import Mp.JQAVH;
import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.ArrayList;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import p653vc.Lx1jI;
import p653vc.TransactionHeader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LNd998w extends RecyclerView.GU39Hcg implements p711xc.MY3jR.InterfaceC2333MY3jR {
    public final Lazy ca3iT;
    public final int dNE3s;
    public final String fdmP9GD;
    public final Stack gmzPK;
    public final int i2VlO;
    public RFQ3AA8 njNibPNp;
    public ArrayList pz7TsV;
    public InterfaceC1603LNd998w vo5p9AUA;
    public ArrayList vskcqLTQ;
    public final Context xINpNt2d;
    public final Stack zYD7SXW6;
    public final int zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends MY3jR {
        public final AppCompatTextView bBHqyf;
        public final /* synthetic */ LNd998w cOkM2;
        public final AppCompatTextView ca3iT;
        public final ConstraintLayout dNE3s;
        public final TextView fdmP9GD;
        public final TextView gmzPK;
        public final AppCompatImageView i2VlO;
        public final RelativeLayout njNibPNp;
        public final ConstraintLayout pz7TsV;
        public final TextView vo5p9AUA;
        public final TextView vskcqLTQ;
        public final ImageView xINpNt2d;
        public final View xnFvJEz;
        public final View zYD7SXW6;
        public final AppCompatTextView zigsCJW;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(final LNd998w lNd998w, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.cOkM2 = lNd998w;
            View viewFindViewById = itemView.findViewById(Mp.W7Cnq5.passbook_entry_row_detail_rl);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById;
            this.njNibPNp = relativeLayout;
            View viewFindViewById2 = relativeLayout.findViewById(Mp.W7Cnq5.tv_receive_type);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.vo5p9AUA = (TextView) viewFindViewById2;
            View viewFindViewById3 = relativeLayout.findViewById(Mp.W7Cnq5.tv_send_receive_time);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.gmzPK = (TextView) viewFindViewById3;
            View viewFindViewById4 = relativeLayout.findViewById(Mp.W7Cnq5.bottom_separator);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.zYD7SXW6 = viewFindViewById4;
            View viewFindViewById5 = relativeLayout.findViewById(Mp.W7Cnq5.iv_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.xINpNt2d = (ImageView) viewFindViewById5;
            View viewFindViewById6 = relativeLayout.findViewById(Mp.W7Cnq5.tv_amount);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.fdmP9GD = (TextView) viewFindViewById6;
            View viewFindViewById7 = relativeLayout.findViewById(Mp.W7Cnq5.passbook_closing_balance);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.vskcqLTQ = (TextView) viewFindViewById7;
            View viewFindViewById8 = itemView.findViewById(Mp.W7Cnq5.clPassbookItem);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            ConstraintLayout constraintLayout = (ConstraintLayout) viewFindViewById8;
            this.pz7TsV = constraintLayout;
            View viewFindViewById9 = itemView.findViewById(Mp.W7Cnq5.clPassbookLoyaltyItem);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            this.dNE3s = (ConstraintLayout) viewFindViewById9;
            View viewFindViewById10 = itemView.findViewById(Mp.W7Cnq5.ivLoyaltyIcon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
            this.i2VlO = (AppCompatImageView) viewFindViewById10;
            View viewFindViewById11 = itemView.findViewById(Mp.W7Cnq5.tvLoyaltyPointInfo);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
            this.zigsCJW = (AppCompatTextView) viewFindViewById11;
            View viewFindViewById12 = itemView.findViewById(Mp.W7Cnq5.tvLoyaltyPointTime);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
            this.ca3iT = (AppCompatTextView) viewFindViewById12;
            View viewFindViewById13 = itemView.findViewById(Mp.W7Cnq5.tvLoyaltyPoint);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
            this.bBHqyf = (AppCompatTextView) viewFindViewById13;
            View viewFindViewById14 = itemView.findViewById(Mp.W7Cnq5.separator);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
            this.xnFvJEz = viewFindViewById14;
            constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.coins.adapter.N1vNRFSd
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LNd998w.AAnYcst.bsO5Vo(lNd998w, this, view);
                }
            });
        }

        public static final void bsO5Vo(LNd998w lNd998w, AAnYcst aAnYcst, View view) {
            InterfaceC1603LNd998w interfaceC1603LNd998wZPJpxWz = lNd998w.zPJpxWz();
            int absoluteAdapterPosition = aAnYcst.getAbsoluteAdapterPosition();
            Object obj = lNd998w.q1ORKN().get(aAnYcst.getPosition());
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            interfaceC1603LNd998wZPJpxWz.n84TFkA9(absoluteAdapterPosition, (p653vc.N1vNRFSd) obj);
        }

        public final ConstraintLayout c1pvtY() {
            return this.dNE3s;
        }

        public final TextView ceTXybVl() {
            return this.gmzPK;
        }

        public final ImageView eImdmIyv() {
            return this.xINpNt2d;
        }

        public final TextView eTQUrp() {
            return this.vskcqLTQ;
        }

        public final TextView egsKh() {
            return this.vo5p9AUA;
        }

        public final AppCompatTextView fk0tr() {
            return this.zigsCJW;
        }

        public final AppCompatTextView jdF33N() {
            return this.bBHqyf;
        }

        public final AppCompatImageView mK94T() {
            return this.i2VlO;
        }

        public final RelativeLayout nyeBEo() {
            return this.njNibPNp;
        }

        public final View sMxPLer() {
            return this.zYD7SXW6;
        }

        public final TextView wtGiK9b() {
            return this.fdmP9GD;
        }

        public final AppCompatTextView z3luKc() {
            return this.ca3iT;
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.coins.adapter.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC1603LNd998w {
        void n84TFkA9(int i10, p653vc.N1vNRFSd n1vNRFSd);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends RecyclerView.GMtmhHQ {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class N1vNRFSd extends MY3jR {
        public final TextView njNibPNp;
        public final /* synthetic */ LNd998w vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(LNd998w lNd998w, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.vo5p9AUA = lNd998w;
            View viewFindViewById = itemView.findViewById(Mp.W7Cnq5.date);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.njNibPNp = (TextView) viewFindViewById;
        }

        public final TextView n84TFkA9() {
            return this.njNibPNp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        boolean bzHsCEa();

        void onLoadMore();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ AppCompatImageView $image;
        final /* synthetic */ Lx1jI $transaction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(AppCompatImageView appCompatImageView, Lx1jI lx1jI, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$image = appCompatImageView;
            this.$transaction = lx1jI;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new W7Cnq5(this.$image, this.$transaction, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
            Context context = this.$image.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            final VVpVRy.MY3jR.C1237MY3jR c1237MY3jROZ7qYn = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), this.$transaction.aXYSYCVY(), null, 2, null).oZ7qYn();
            final AppCompatImageView appCompatImageView = this.$image;
            appCompatImageView.post(new Runnable() { // from class: net.one97.paytm.coins.adapter.W7Cnq5
                @Override // java.lang.Runnable
                public final void run() {
                    VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jROZ7qYn, appCompatImageView, null, 2, null);
                }
            });
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ ImageView $image;
        final /* synthetic */ Lx1jI $transaction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(ImageView imageView, Lx1jI lx1jI, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$image = imageView;
            this.$transaction = lx1jI;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new XbU7b(this.$image, this.$transaction, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
            Context context = this.$image.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            final VVpVRy.MY3jR.C1237MY3jR c1237MY3jROZ7qYn = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), this.$transaction.aXYSYCVY(), null, 2, null).oZ7qYn();
            final ImageView imageView = this.$image;
            imageView.post(new Runnable() { // from class: net.one97.paytm.coins.adapter.XbU7b
                @Override // java.lang.Runnable
                public final void run() {
                    VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jROZ7qYn, imageView, null, 2, null);
                }
            });
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public LNd998w(RFQ3AA8 listener, InterfaceC1603LNd998w itemOperationsListener, Stack headerViewObj, Stack customViewObj, Context context, String userType) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(itemOperationsListener, "itemOperationsListener");
        Intrinsics.checkNotNullParameter(headerViewObj, "headerViewObj");
        Intrinsics.checkNotNullParameter(customViewObj, "customViewObj");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userType, "userType");
        this.njNibPNp = listener;
        this.vo5p9AUA = itemOperationsListener;
        this.gmzPK = headerViewObj;
        this.zYD7SXW6 = customViewObj;
        this.xINpNt2d = context;
        this.fdmP9GD = userType;
        this.vskcqLTQ = new ArrayList();
        this.pz7TsV = new ArrayList();
        this.i2VlO = 1;
        this.zigsCJW = 2;
        this.ca3iT = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.coins.adapter.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LNd998w.uTIfLNK0(this.njNibPNp);
            }
        });
    }

    private final LayoutInflater qLLw0g() {
        Object value = this.ca3iT.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LayoutInflater) value;
    }

    public static final LayoutInflater uTIfLNK0(LNd998w lNd998w) {
        return LayoutInflater.from(lNd998w.xINpNt2d);
    }

    @Override // p711xc.MY3jR.InterfaceC2333MY3jR
    public int aXYSYCVY(int i10) {
        while (!eLbhX59K(i10)) {
            i10--;
            if (i10 < 0) {
                return 0;
            }
        }
        return i10;
    }

    @Override // p711xc.MY3jR.InterfaceC2333MY3jR
    public boolean eLbhX59K(int i10) {
        try {
            return this.vskcqLTQ.get(i10) instanceof TransactionHeader;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        ArrayList arrayList = this.pz7TsV;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        return this.vskcqLTQ.get(i10) instanceof TransactionHeader ? this.dNE3s : this.i2VlO;
    }

    @Override // p711xc.MY3jR.InterfaceC2333MY3jR
    public void ivfTYNl(View header, int i10) {
        Intrinsics.checkNotNullParameter(header, "header");
        TextView textView = (TextView) header.findViewById(Mp.W7Cnq5.date);
        Object obj = this.vskcqLTQ.get(i10);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type net.one97.paytm.coins.model.TransactionHeader");
        textView.setText(((TransactionHeader) obj).getTxnDate());
        rJCQt16(textView);
    }

    public final void jAM6dcNA(Lx1jI lx1jI, AAnYcst aAnYcst) {
        if (this.fdmP9GD.length() == 0) {
            if (lx1jI.oZ7qYn()) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new XbU7b(aAnYcst.eImdmIyv(), lx1jI, null), 3, null);
            } else {
                aAnYcst.eImdmIyv().setImageDrawable(lx1jI.eszJ2B0a());
            }
            aAnYcst.wtGiK9b().setText(lx1jI.zDWsfFRp());
            aAnYcst.egsKh().setText(lx1jI.ivfTYNl());
            aAnYcst.ceTXybVl().setText(lx1jI.osx7Pl0E());
            aAnYcst.eTQUrp().setText(lx1jI.eLbhX59K());
            aAnYcst.nyeBEo().setVisibility(0);
            aAnYcst.c1pvtY().setVisibility(8);
            return;
        }
        aAnYcst.nyeBEo().setVisibility(8);
        aAnYcst.c1pvtY().setVisibility(0);
        aAnYcst.fk0tr().setText(lx1jI.ivfTYNl());
        aAnYcst.z3luKc().setText(lx1jI.osx7Pl0E());
        aAnYcst.jdF33N().setText(lx1jI.zDWsfFRp());
        if (!lx1jI.oZ7qYn()) {
            aAnYcst.mK94T().setImageDrawable(lx1jI.eszJ2B0a());
        } else {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new W7Cnq5(aAnYcst.mK94T(), lx1jI, null), 3, null);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public MY3jR onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i10 == this.dNE3s) {
            if (this.gmzPK.isEmpty()) {
                View viewInflate = qLLw0g().inflate(GU39Hcg.coins_new_search_header_item, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                return new N1vNRFSd(this, viewInflate);
            }
            Object objPop = this.gmzPK.pop();
            Intrinsics.checkNotNullExpressionValue(objPop, "pop(...)");
            return new N1vNRFSd(this, (View) objPop);
        }
        Stack stack = this.zYD7SXW6;
        if (stack == null || stack.isEmpty()) {
            View viewInflate2 = qLLw0g().inflate(GU39Hcg.coins_subwallet_txn_item_layout, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
            return new AAnYcst(this, viewInflate2);
        }
        Object objPop2 = this.zYD7SXW6.pop();
        Intrinsics.checkNotNullExpressionValue(objPop2, "pop(...)");
        return new AAnYcst(this, (View) objPop2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ baseTransactionsHolder, int i10) {
        Intrinsics.checkNotNullParameter(baseTransactionsHolder, "baseTransactionsHolder");
        Object obj = this.pz7TsV.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        Lx1jI lx1jI = (Lx1jI) obj;
        if (baseTransactionsHolder instanceof AAnYcst) {
            AAnYcst aAnYcst = (AAnYcst) baseTransactionsHolder;
            jAM6dcNA(lx1jI, aAnYcst);
            if (i10 + 1 == this.vskcqLTQ.size() && !this.njNibPNp.bzHsCEa()) {
                aAnYcst.sMxPLer().setVisibility(8);
            }
        } else if (baseTransactionsHolder instanceof N1vNRFSd) {
            N1vNRFSd n1vNRFSd = (N1vNRFSd) baseTransactionsHolder;
            n1vNRFSd.n84TFkA9().setText(lx1jI.dUI84());
            rJCQt16(n1vNRFSd.n84TFkA9());
        }
        if (i10 == (this.pz7TsV.size() - 1) - this.zigsCJW) {
            this.njNibPNp.onLoadMore();
        }
    }

    @Override // p711xc.MY3jR.InterfaceC2333MY3jR
    public int osx7Pl0E(int i10) {
        return this.vskcqLTQ.get(i10) instanceof TransactionHeader ? GU39Hcg.coins_new_search_header_item : GU39Hcg.coins_subwallet_txn_item_layout;
    }

    public final ArrayList q1ORKN() {
        return this.vskcqLTQ;
    }

    public final void rJCQt16(TextView textView) {
        if (this.fdmP9GD.length() <= 0) {
            if (textView != null) {
                textView.setTypeface(Typeface.create("sans-serif-medium", 1));
            }
        } else if (textView != null) {
            textView.setTextAppearance(JQAVH.header_loyalty_style);
            p682wc.RFQ3AA8 rfq3aa8 = p682wc.RFQ3AA8.eszJ2B0a;
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iAXYSYCVY = (int) rfq3aa8.aXYSYCVY(context, 16.0f);
            Context context2 = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            int iAXYSYCVY2 = (int) rfq3aa8.aXYSYCVY(context2, 10.0f);
            Context context3 = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            textView.setPadding(iAXYSYCVY, iAXYSYCVY2, 0, (int) rfq3aa8.aXYSYCVY(context3, 10.0f));
        }
    }

    public final void rtsRj(ArrayList arrayList, ArrayList sanitizedList) {
        Intrinsics.checkNotNullParameter(sanitizedList, "sanitizedList");
        this.pz7TsV = sanitizedList;
        if (arrayList != null) {
            this.vskcqLTQ = arrayList;
            notifyDataSetChanged();
        }
    }

    public final InterfaceC1603LNd998w zPJpxWz() {
        return this.vo5p9AUA;
    }
}
