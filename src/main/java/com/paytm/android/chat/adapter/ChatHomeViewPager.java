package com.paytm.android.chat.adapter;

import M2.JQAVH;
import O7.N1vNRFSd;
import android.content.Context;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.paging.H8UuVVi;
import androidx.recyclerview.widget.Gyx10a;
import androidx.recyclerview.widget.HicDZW;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.chat.Bv3FS;
import com.paytm.android.chat.adapter.ChatHomeViewPager;
import com.paytm.android.chat.utils.LksRT6;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class ChatHomeViewPager extends Gyx10a {
    public MY3jR.N1vNRFSd njNibPNp;
    public final int vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public final class ChannelListViewHolder extends RecyclerView.GMtmhHQ {
        public final LinearLayoutManager gmzPK;
        public final JQAVH njNibPNp;
        public final com.paytm.android.chat.adapter.MY3jR vo5p9AUA;
        public final /* synthetic */ ChatHomeViewPager xINpNt2d;
        public long zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends RecyclerView.AXWzg4r {
            public final /* synthetic */ Ref.BooleanRef aXYSYCVY;
            public final /* synthetic */ ChatHomeViewPager eLbhX59K;

            public MY3jR(Ref.BooleanRef booleanRef, ChatHomeViewPager chatHomeViewPager) {
                this.aXYSYCVY = booleanRef;
                this.eLbhX59K = chatHomeViewPager;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
            public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, i10, i11);
                int iFindFirstVisibleItemPosition = ChannelListViewHolder.this.gmzPK.findFirstVisibleItemPosition();
                Ref.BooleanRef booleanRef = this.aXYSYCVY;
                if (booleanRef.element) {
                    List currentList = this.eLbhX59K.getCurrentList();
                    Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
                    LksRT6 lksRT6 = (LksRT6) CollectionsKt.getOrNull(currentList, ChannelListViewHolder.this.getBindingAdapterPosition());
                    boolean z10 = false;
                    if (lksRT6 != null && lksRT6.eLbhX59K()) {
                        z10 = true;
                    }
                    booleanRef.element = z10;
                    if (this.aXYSYCVY.element) {
                        if (iFindFirstVisibleItemPosition <= 3) {
                            ConstraintLayout ivScrollToUp = ChannelListViewHolder.this.eTQUrp().vo5p9AUA;
                            Intrinsics.checkNotNullExpressionValue(ivScrollToUp, "ivScrollToUp");
                            if (Bv3FS.rJCQt16(ivScrollToUp)) {
                                ConstraintLayout ivScrollToUp2 = ChannelListViewHolder.this.eTQUrp().vo5p9AUA;
                                Intrinsics.checkNotNullExpressionValue(ivScrollToUp2, "ivScrollToUp");
                                Bv3FS.qLLw0g(ivScrollToUp2);
                                return;
                            }
                            return;
                        }
                        if (i11 > 0) {
                            ConstraintLayout ivScrollToUp3 = ChannelListViewHolder.this.eTQUrp().vo5p9AUA;
                            Intrinsics.checkNotNullExpressionValue(ivScrollToUp3, "ivScrollToUp");
                            if (Bv3FS.rJCQt16(ivScrollToUp3)) {
                                return;
                            }
                            com.paytm.android.chat.adapter.MY3jR.N1vNRFSd n1vNRFSdRjljd6i = this.eLbhX59K.rjljd6i();
                            if (n1vNRFSdRjljd6i != null) {
                                n1vNRFSdRjljd6i.gUh8W();
                            }
                            ConstraintLayout ivScrollToUp4 = ChannelListViewHolder.this.eTQUrp().vo5p9AUA;
                            Intrinsics.checkNotNullExpressionValue(ivScrollToUp4, "ivScrollToUp");
                            Bv3FS.nyeBEo(ivScrollToUp4);
                        }
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChannelListViewHolder(ChatHomeViewPager chatHomeViewPager, JQAVH binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.xINpNt2d = chatHomeViewPager;
            this.njNibPNp = binding;
            com.paytm.android.chat.adapter.MY3jR mY3jR = new com.paytm.android.chat.adapter.MY3jR(new com.paytm.android.chat.utils.JQAVH());
            this.vo5p9AUA = mY3jR;
            final Context context = binding.getRoot().getContext();
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context) { // from class: com.paytm.android.chat.adapter.ChatHomeViewPager$ChannelListViewHolder$layoutManager$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.VI3TfJlk
                public void onLayoutChildren(RecyclerView.Jg4Z0Io9 recycler, RecyclerView.IMpOqqn state) {
                    try {
                        super.onLayoutChildren(recycler, state);
                    } catch (Exception e10) {
                        e10.toString();
                    }
                }

                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.VI3TfJlk
                public boolean supportsPredictiveItemAnimations() {
                    return false;
                }
            };
            this.gmzPK = linearLayoutManager;
            binding.gmzPK.setLayoutManager(linearLayoutManager);
            mY3jR.setStateRestorationPolicy(RecyclerView.GU39Hcg.MY3jR.PREVENT_WHEN_EMPTY);
            binding.gmzPK.setAdapter(mY3jR);
            binding.gmzPK.setHasFixedSize(true);
            RecyclerView recyclerView = binding.gmzPK;
            HicDZW hicDZW = new HicDZW();
            hicDZW.bsO5Vo(150L);
            hicDZW.sMxPLer(0L);
            hicDZW.eImdmIyv(200L);
            hicDZW.mK94T(100L);
            recyclerView.setItemAnimator(hicDZW);
            mY3jR.c1pvtY(chatHomeViewPager.rjljd6i());
            mY3jR.qLLw0g(new Function1() { // from class: f2.XbU7b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ChatHomeViewPager.ChannelListViewHolder.eImdmIyv((androidx.paging.JQAVH) obj);
                }
            });
            nyeBEo();
        }

        public static final Unit eImdmIyv(androidx.paging.JQAVH loadStates) {
            Intrinsics.checkNotNullParameter(loadStates, "loadStates");
            boolean z10 = loadStates.zDWsfFRp() instanceof H8UuVVi.AAnYcst;
            boolean z11 = loadStates.eszJ2B0a() instanceof H8UuVVi.AAnYcst;
            boolean z12 = loadStates.eLbhX59K() instanceof H8UuVVi.AAnYcst;
            if (!z10 && !z11 && !z12) {
                T2.MY3jR.eszJ2B0a.supclA();
            }
            return Unit.INSTANCE;
        }

        public static final void egsKh(ChannelListViewHolder channelListViewHolder, int i10) {
            channelListViewHolder.gmzPK.scrollToPosition(i10);
            channelListViewHolder.z3luKc(i10);
            channelListViewHolder.zYD7SXW6++;
        }

        public static final Unit fk0tr(ChannelListViewHolder channelListViewHolder, Parcelable parcelable) {
            RecyclerView.VI3TfJlk layoutManager = channelListViewHolder.njNibPNp.gmzPK.getLayoutManager();
            if (layoutManager != null) {
                layoutManager.onRestoreInstanceState(parcelable);
            }
            return Unit.INSTANCE;
        }

        public static final void wtGiK9b(ChannelListViewHolder channelListViewHolder, ChatHomeViewPager chatHomeViewPager, View view) {
            channelListViewHolder.z3luKc(0);
            com.paytm.android.chat.adapter.MY3jR.N1vNRFSd n1vNRFSdRjljd6i = chatHomeViewPager.rjljd6i();
            if (n1vNRFSdRjljd6i != null) {
                n1vNRFSdRjljd6i.iH2Sq1o7();
            }
        }

        private final void z3luKc(final int i10) {
            if (this.njNibPNp.gmzPK.canScrollVertically(-1)) {
                this.njNibPNp.gmzPK.postDelayed(new Runnable() { // from class: f2.HicDZW
                    @Override // java.lang.Runnable
                    public final void run() {
                        ChatHomeViewPager.ChannelListViewHolder.egsKh(this.njNibPNp, i10);
                    }
                }, this.zYD7SXW6 * 300);
            } else {
                this.zYD7SXW6 = 0L;
            }
        }

        public final JQAVH eTQUrp() {
            return this.njNibPNp;
        }

        public final void jdF33N(LksRT6 item, int i10) {
            Intrinsics.checkNotNullParameter(item, "item");
            RecyclerView.VI3TfJlk layoutManager = this.njNibPNp.gmzPK.getLayoutManager();
            final Parcelable parcelableOnSaveInstanceState = layoutManager != null ? layoutManager.onSaveInstanceState() : null;
            com.paytm.android.chat.adapter.MY3jR.N1vNRFSd n1vNRFSdRjljd6i = this.xINpNt2d.rjljd6i();
            if (n1vNRFSdRjljd6i != null) {
                n1vNRFSdRjljd6i.sgCXktTD(this.vo5p9AUA, item.eszJ2B0a().eszJ2B0a(), i10, new Function0() { // from class: f2.W7Cnq5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatHomeViewPager.ChannelListViewHolder.fk0tr(this.njNibPNp, parcelableOnSaveInstanceState);
                    }
                });
            }
        }

        public final void nyeBEo() {
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = true;
            ConstraintLayout constraintLayout = this.njNibPNp.vo5p9AUA;
            final ChatHomeViewPager chatHomeViewPager = this.xINpNt2d;
            constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: f2.GU39Hcg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChatHomeViewPager.ChannelListViewHolder.wtGiK9b(this.njNibPNp, chatHomeViewPager, view);
                }
            });
            this.njNibPNp.gmzPK.addOnScrollListener(new MY3jR(booleanRef, this.xINpNt2d));
        }
    }

    public ChatHomeViewPager() {
        super(N1vNRFSd.eszJ2B0a(CJRCommonNetworkCall.VerticalId.CHAT, new com.paytm.android.chat.utils.H8UuVVi()));
        this.vo5p9AUA = 10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        return this.vo5p9AUA;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        recyclerView.getRecycledViewPool().uYRSwDm(this.vo5p9AUA, 0);
        super.onAttachedToRecyclerView(recyclerView);
        recyclerView.setItemAnimator(null);
    }

    public final void q1ORKN(MY3jR.N1vNRFSd n1vNRFSd) {
        this.njNibPNp = n1vNRFSd;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public ChannelListViewHolder onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        JQAVH jqavhELbhX59K = JQAVH.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(jqavhELbhX59K, "inflate(...)");
        return new ChannelListViewHolder(this, jqavhELbhX59K);
    }

    public final MY3jR.N1vNRFSd rjljd6i() {
        return this.njNibPNp;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ChannelListViewHolder holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object item = getItem(i10);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        holder.jdF33N((LksRT6) item, i10);
    }
}
