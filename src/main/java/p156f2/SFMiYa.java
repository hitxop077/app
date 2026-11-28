package p156f2;

import M2.IMpOqqn;
import M2.RkdvoZ;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.Gyx10a;
import androidx.recyclerview.widget.JQAVH;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.chat.Bv3FS;
import com.paytm.android.chat.LksRT6;
import com.paytm.android.chat.data.models.messages.ChatMessageDataModel;
import com.paytm.android.chat.data.models.messages.XbU7b;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.utils.JmXmcSi;
import com.paytm.android.chat.utils.Lx1jI;
import com.paytm.android.chat.view.AudioPlayView;
import com.paytm.android.chat.view.CircleProgressBar;
import com.paytm.android.chat.view.RoundCornerImageView;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.SFConstants;
import p274it.sephiroth.android.library.imagezoom.ImageViewTouch;
import p274it.sephiroth.android.library.imagezoom.ImageViewTouchBase;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class SFMiYa extends Gyx10a {
    public String gmzPK;
    public final H8UuVVi njNibPNp;
    public com.paytm.android.chat.managers.syncing.MY3jR vo5p9AUA;
    public final HashMap zYD7SXW6;
    public static final AAnYcst xINpNt2d = new AAnYcst(null);
    public static final int fdmP9GD = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w extends RecyclerView.GMtmhHQ {
        public final IMpOqqn njNibPNp;
        public final /* synthetic */ SFMiYa vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(SFMiYa sFMiYa, IMpOqqn mBinding) {
            super(mBinding.getRoot());
            Intrinsics.checkNotNullParameter(mBinding, "mBinding");
            this.vo5p9AUA = sFMiYa;
            this.njNibPNp = mBinding;
        }

        public static final void sMxPLer(String str, SFMiYa sFMiYa, ChatMessageDataModel chatMessageDataModel, View view) {
            if (StringsKt.isBlank(str)) {
                sFMiYa.q1ORKN().r5PETn(chatMessageDataModel);
            } else {
                sFMiYa.q1ORKN().jQ1un5PA(chatMessageDataModel);
            }
        }

        public final void bsO5Vo(final ChatMessageDataModel chatMessageDataModel) {
            Intrinsics.checkNotNullParameter(chatMessageDataModel, "chatMessageDataModel");
            this.njNibPNp.zYD7SXW6.setText(chatMessageDataModel.fileName);
            this.njNibPNp.xINpNt2d.setText(this.itemView.getContext().getString(LksRT6.chat_shared_on, AppUtilKt.zPJpxWz(chatMessageDataModel.time)));
            final String str = chatMessageDataModel.localFileUri;
            if (str == null) {
                str = "";
            }
            if (StringsKt.isBlank(str)) {
                this.njNibPNp.gmzPK.setText(this.itemView.getContext().getString(LksRT6.chat_download_document));
            } else {
                this.njNibPNp.gmzPK.setText(this.itemView.getContext().getString(LksRT6.chat_view_document));
            }
            TextView textView = this.njNibPNp.gmzPK;
            final SFMiYa sFMiYa = this.vo5p9AUA;
            textView.setOnClickListener(new View.OnClickListener() { // from class: f2.U080F
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SFMiYa.LNd998w.sMxPLer(str, sFMiYa, chatMessageDataModel, view);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends RecyclerView.GMtmhHQ {
        public final M2.LksRT6 njNibPNp;
        public final /* synthetic */ SFMiYa vo5p9AUA;

        /* JADX INFO: renamed from: f2.SFMiYa$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1362MY3jR implements SeekBar.OnSeekBarChangeListener {
            public final /* synthetic */ ChatMessageDataModel aXYSYCVY;
            public final /* synthetic */ SFMiYa eszJ2B0a;

            public C1362MY3jR(SFMiYa sFMiYa, ChatMessageDataModel chatMessageDataModel) {
                this.eszJ2B0a = sFMiYa;
                this.aXYSYCVY = chatMessageDataModel;
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
                Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                if (z10) {
                    this.eszJ2B0a.q1ORKN().m7KrVcu(i10);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
                Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                this.eszJ2B0a.q1ORKN().owktvLvb();
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                H8UuVVi h8UuVViQ1ORKN = this.eszJ2B0a.q1ORKN();
                String fileUrl = this.aXYSYCVY.fileUrl;
                Intrinsics.checkNotNullExpressionValue(fileUrl, "fileUrl");
                h8UuVViQ1ORKN.wzitIAJ8(fileUrl, this.aXYSYCVY.messageId.toString());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(SFMiYa sFMiYa, M2.LksRT6 mBinding) {
            super(mBinding.getRoot());
            Intrinsics.checkNotNullParameter(mBinding, "mBinding");
            this.vo5p9AUA = sFMiYa;
            this.njNibPNp = mBinding;
        }

        public static final void sMxPLer(MY3jR mY3jR, SFMiYa sFMiYa, ChatMessageDataModel chatMessageDataModel, View view) {
            if (JmXmcSi.aXYSYCVY()) {
                if (mY3jR.njNibPNp.vo5p9AUA.zPJpxWz()) {
                    sFMiYa.q1ORKN().owktvLvb();
                } else {
                    sFMiYa.zYD7SXW6.put(chatMessageDataModel.fileUrl + chatMessageDataModel.messageId, mY3jR.njNibPNp.vo5p9AUA);
                    H8UuVVi h8UuVViQ1ORKN = sFMiYa.q1ORKN();
                    String fileUrl = chatMessageDataModel.fileUrl;
                    Intrinsics.checkNotNullExpressionValue(fileUrl, "fileUrl");
                    h8UuVViQ1ORKN.wzitIAJ8(fileUrl, chatMessageDataModel.messageId.toString());
                }
                sFMiYa.gmzPK = chatMessageDataModel.fileUrl + chatMessageDataModel.messageId;
            }
        }

        public final void bsO5Vo(final ChatMessageDataModel chatMessageDataModel) {
            Intrinsics.checkNotNullParameter(chatMessageDataModel, "chatMessageDataModel");
            this.njNibPNp.zYD7SXW6.setText(chatMessageDataModel.fileName);
            this.njNibPNp.xINpNt2d.setText(this.itemView.getContext().getString(LksRT6.chat_shared_on, AppUtilKt.zPJpxWz(chatMessageDataModel.time)));
            ImageView imagePlay = this.njNibPNp.vo5p9AUA.getImagePlay();
            Intrinsics.checkNotNullExpressionValue(imagePlay, "getImagePlay(...)");
            final SFMiYa sFMiYa = this.vo5p9AUA;
            imagePlay.setOnClickListener(new View.OnClickListener() { // from class: f2.VVpVRy
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SFMiYa.MY3jR.sMxPLer(this.njNibPNp, sFMiYa, chatMessageDataModel, view);
                }
            });
            this.njNibPNp.vo5p9AUA.getAudioBar().setOnSeekBarChangeListener(new C1362MY3jR(this.vo5p9AUA, chatMessageDataModel));
            this.njNibPNp.vo5p9AUA.setTag(chatMessageDataModel.fileUrl + chatMessageDataModel.messageId);
            if (StringsKt.isBlank(this.vo5p9AUA.gmzPK) || Intrinsics.areEqual(this.vo5p9AUA.gmzPK, this.njNibPNp.vo5p9AUA.getTag())) {
                return;
            }
            this.njNibPNp.vo5p9AUA.setAudioTime(0, 0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends JQAVH.XbU7b {
        @Override // androidx.recyclerview.widget.JQAVH.XbU7b
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public boolean areItemsTheSame(ChatMessageDataModel oldItem, ChatMessageDataModel newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem.uniqueKey, newItem.uniqueKey);
        }

        @Override // androidx.recyclerview.widget.JQAVH.XbU7b
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public boolean areContentsTheSame(ChatMessageDataModel oldItem, ChatMessageDataModel newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            if (Intrinsics.areEqual(oldItem.customType, newItem.customType) && Intrinsics.areEqual(oldItem.createdAt, newItem.createdAt) && Intrinsics.areEqual(oldItem.updatedAt, newItem.updatedAt) && Intrinsics.areEqual(oldItem.messageId, newItem.messageId) && Intrinsics.areEqual(oldItem.fileUrl, newItem.fileUrl) && Intrinsics.areEqual(oldItem.fileDownloadManagerId, newItem.fileDownloadManagerId) && Intrinsics.areEqual(oldItem.localFileUri, newItem.localFileUri) && Intrinsics.areEqual(oldItem.downloadProgress, newItem.downloadProgress)) {
                return ((oldItem instanceof XbU7b) && (newItem instanceof XbU7b) && !Intrinsics.areEqual(((XbU7b) oldItem).vo5p9AUA, ((XbU7b) newItem).vo5p9AUA)) ? false : true;
            }
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFMiYa(H8UuVVi listener) {
        super(new RFQ3AA8());
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.njNibPNp = listener;
        N2.MY3jR.eszJ2B0a().ivfTYNl(this);
        this.gmzPK = "";
        this.zYD7SXW6 = new HashMap();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        String str = ((ChatMessageDataModel) getItem(i10)).customType;
        if (str == null) {
            return 101;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == 2189724) {
            str.equals("File");
            return 101;
        }
        if (iHashCode != 63613878) {
            return (iHashCode == 70760763 && str.equals(SFConstants.IMAGE)) ? 100 : 101;
        }
        return !str.equals("Audio") ? 101 : 102;
    }

    public final void mTWLV(int i10, int i11) {
        AudioPlayView audioPlayView = (AudioPlayView) this.zYD7SXW6.get(this.gmzPK);
        if (audioPlayView != null && audioPlayView.getTag() != null && Intrinsics.areEqual(audioPlayView.getTag(), this.gmzPK)) {
            audioPlayView.setAudioTime(i10, i11);
        }
        if (this.zYD7SXW6.size() > 1) {
            String str = "";
            for (Object obj : this.zYD7SXW6.keySet()) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) obj;
                if (!Intrinsics.areEqual(str2, this.gmzPK)) {
                    AudioPlayView audioPlayView2 = (AudioPlayView) this.zYD7SXW6.get(str2);
                    if (audioPlayView2 != null) {
                        audioPlayView2.setAudioTime(0, 0);
                        audioPlayView2.setImagePlay(false);
                        if (audioPlayView2.getImagePlay() != null) {
                            audioPlayView2.getImagePlay().setTag(Boolean.FALSE);
                        }
                    }
                    str = str2;
                }
            }
            TypeIntrinsics.asMutableMap(this.zYD7SXW6).remove(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int i10) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        switch (holder.getItemViewType()) {
            case 100:
                Object item = getItem(i10);
                Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.paytm.android.chat.data.models.messages.ChatMessageDataModel");
                ((N1vNRFSd) holder).eImdmIyv((ChatMessageDataModel) item);
                return;
            case 101:
                Object item2 = getItem(i10);
                Intrinsics.checkNotNull(item2, "null cannot be cast to non-null type com.paytm.android.chat.data.models.messages.ChatMessageDataModel");
                ((LNd998w) holder).bsO5Vo((ChatMessageDataModel) item2);
                return;
            case 102:
                Object item3 = getItem(i10);
                Intrinsics.checkNotNull(item3, "null cannot be cast to non-null type com.paytm.android.chat.data.models.messages.ChatMessageDataModel");
                ((MY3jR) holder).bsO5Vo((ChatMessageDataModel) item3);
                return;
            default:
                throw new NullPointerException("View holder for type " + holder.getItemViewType() + " not found");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        switch (i10) {
            case 100:
                RkdvoZ rkdvoZELbhX59K = RkdvoZ.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(rkdvoZELbhX59K, "inflate(...)");
                return new N1vNRFSd(this, rkdvoZELbhX59K);
            case 101:
                IMpOqqn iMpOqqnELbhX59K = IMpOqqn.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(iMpOqqnELbhX59K, "inflate(...)");
                return new LNd998w(this, iMpOqqnELbhX59K);
            case 102:
                M2.LksRT6 lksRT6ELbhX59K = M2.LksRT6.eLbhX59K(LayoutInflater.from(parent.getContext()), parent, false);
                Intrinsics.checkNotNullExpressionValue(lksRT6ELbhX59K, "inflate(...)");
                return new MY3jR(this, lksRT6ELbhX59K);
            default:
                throw new NullPointerException("View holder for type " + i10 + " not found");
        }
    }

    public final H8UuVVi q1ORKN() {
        return this.njNibPNp;
    }

    public final void rJCQt16(boolean z10) {
        AudioPlayView audioPlayView = (AudioPlayView) this.zYD7SXW6.get(this.gmzPK);
        if (audioPlayView != null && audioPlayView.getTag() != null && Intrinsics.areEqual(audioPlayView.getTag(), this.gmzPK)) {
            audioPlayView.setImagePlay(z10);
            audioPlayView.getImagePlay().setTag(Boolean.valueOf(z10));
        }
        if (this.zYD7SXW6.size() > 1) {
            String str = "";
            for (Object obj : this.zYD7SXW6.keySet()) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) obj;
                if (!Intrinsics.areEqual(str2, this.gmzPK)) {
                    AudioPlayView audioPlayView2 = (AudioPlayView) this.zYD7SXW6.get(str2);
                    if (audioPlayView2 != null) {
                        audioPlayView2.setImagePlay(false);
                        if (audioPlayView2.getImagePlay() != null) {
                            audioPlayView2.getImagePlay().setTag(Boolean.FALSE);
                        }
                    }
                    str = str2;
                }
            }
            TypeIntrinsics.asMutableMap(this.zYD7SXW6).remove(str);
        }
    }

    public final com.paytm.android.chat.managers.syncing.MY3jR uTIfLNK0() {
        com.paytm.android.chat.managers.syncing.MY3jR mY3jR = this.vo5p9AUA;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("syncManager");
        return null;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class N1vNRFSd extends RecyclerView.GMtmhHQ {
        public final RkdvoZ njNibPNp;
        public final /* synthetic */ SFMiYa vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(SFMiYa sFMiYa, RkdvoZ mBinding) {
            super(mBinding.getRoot());
            Intrinsics.checkNotNullParameter(mBinding, "mBinding");
            this.vo5p9AUA = sFMiYa;
            this.njNibPNp = mBinding;
        }

        public static final void eTQUrp(SFMiYa sFMiYa, ChatMessageDataModel chatMessageDataModel, View view) {
            sFMiYa.q1ORKN().r5PETn(chatMessageDataModel);
        }

        public static final boolean mK94T(N1vNRFSd n1vNRFSd, View view, MotionEvent motionEvent) {
            if (n1vNRFSd.njNibPNp.fdmP9GD.getScale() > 1.0f) {
                n1vNRFSd.njNibPNp.fdmP9GD.getParent().requestDisallowInterceptTouchEvent(true);
            } else {
                n1vNRFSd.njNibPNp.fdmP9GD.getParent().requestDisallowInterceptTouchEvent(false);
            }
            return false;
        }

        public static final void nyeBEo(N1vNRFSd n1vNRFSd, SFMiYa sFMiYa, ChatMessageDataModel chatMessageDataModel, View view) {
            ImageView imageGroupChatImageDown = n1vNRFSd.njNibPNp.xINpNt2d;
            Intrinsics.checkNotNullExpressionValue(imageGroupChatImageDown, "imageGroupChatImageDown");
            Bv3FS.qLLw0g(imageGroupChatImageDown);
            sFMiYa.q1ORKN().r5PETn(chatMessageDataModel);
        }

        public final void eImdmIyv(final ChatMessageDataModel chatMessageDataModel) {
            Uri uri;
            String str;
            Intrinsics.checkNotNullParameter(chatMessageDataModel, "chatMessageDataModel");
            XbU7b xbU7b = chatMessageDataModel instanceof XbU7b ? (XbU7b) chatMessageDataModel : null;
            this.njNibPNp.vo5p9AUA.setIndeterminate(false);
            if (xbU7b != null) {
                String str2 = xbU7b.localFileUri;
                if (str2 == null) {
                    str2 = "";
                }
                try {
                    uri = !StringsKt.isBlank(str2) ? Uri.parse(str2) : null;
                } catch (Exception unused) {
                }
                if (uri != null) {
                    ConstraintLayout containerNonDownloaded = this.njNibPNp.gmzPK;
                    Intrinsics.checkNotNullExpressionValue(containerNonDownloaded, "containerNonDownloaded");
                    Bv3FS.qLLw0g(containerNonDownloaded);
                    ImageViewTouch ivFullScreen = this.njNibPNp.fdmP9GD;
                    Intrinsics.checkNotNullExpressionValue(ivFullScreen, "ivFullScreen");
                    Bv3FS.nyeBEo(ivFullScreen);
                    this.njNibPNp.fdmP9GD.setDisplayType(ImageViewTouchBase.LNd998w.FIT_TO_SCREEN);
                    Context context = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(Lx1jI.eLbhX59K(context, false, false, 6, null), uri, null, 2, null).sgCXktTD(B7.JQAVH.HIGH).rjljd6i(), this.njNibPNp.fdmP9GD, null, 2, null);
                } else if (!this.vo5p9AUA.uTIfLNK0().rJCQt16() || (str = xbU7b.vo5p9AUA) == null || StringsKt.isBlank(str)) {
                    ConstraintLayout containerNonDownloaded2 = this.njNibPNp.gmzPK;
                    Intrinsics.checkNotNullExpressionValue(containerNonDownloaded2, "containerNonDownloaded");
                    Bv3FS.nyeBEo(containerNonDownloaded2);
                    ImageViewTouch ivFullScreen2 = this.njNibPNp.fdmP9GD;
                    Intrinsics.checkNotNullExpressionValue(ivFullScreen2, "ivFullScreen");
                    Bv3FS.qLLw0g(ivFullScreen2);
                    Group groupNonDownloaded = this.njNibPNp.zYD7SXW6;
                    Intrinsics.checkNotNullExpressionValue(groupNonDownloaded, "groupNonDownloaded");
                    Bv3FS.uTIfLNK0(groupNonDownloaded);
                    TextView tvDownload = this.njNibPNp.i2VlO;
                    Intrinsics.checkNotNullExpressionValue(tvDownload, "tvDownload");
                    Bv3FS.nyeBEo(tvDownload);
                    ImageView ivThumbnailNoInternet = this.njNibPNp.pz7TsV;
                    Intrinsics.checkNotNullExpressionValue(ivThumbnailNoInternet, "ivThumbnailNoInternet");
                    Bv3FS.nyeBEo(ivThumbnailNoInternet);
                    this.njNibPNp.zigsCJW.setText(chatMessageDataModel.fileName);
                    this.njNibPNp.ca3iT.setText(this.itemView.getContext().getString(LksRT6.chat_shared_on, AppUtilKt.zPJpxWz(chatMessageDataModel.time)));
                    Unit unit = Unit.INSTANCE;
                } else {
                    ConstraintLayout containerNonDownloaded3 = this.njNibPNp.gmzPK;
                    Intrinsics.checkNotNullExpressionValue(containerNonDownloaded3, "containerNonDownloaded");
                    Bv3FS.nyeBEo(containerNonDownloaded3);
                    ImageViewTouch ivFullScreen3 = this.njNibPNp.fdmP9GD;
                    Intrinsics.checkNotNullExpressionValue(ivFullScreen3, "ivFullScreen");
                    Bv3FS.qLLw0g(ivFullScreen3);
                    Group groupNonDownloaded2 = this.njNibPNp.zYD7SXW6;
                    Intrinsics.checkNotNullExpressionValue(groupNonDownloaded2, "groupNonDownloaded");
                    Bv3FS.nyeBEo(groupNonDownloaded2);
                    TextView tvDownload2 = this.njNibPNp.i2VlO;
                    Intrinsics.checkNotNullExpressionValue(tvDownload2, "tvDownload");
                    Bv3FS.qLLw0g(tvDownload2);
                    ImageView ivThumbnailNoInternet2 = this.njNibPNp.pz7TsV;
                    Intrinsics.checkNotNullExpressionValue(ivThumbnailNoInternet2, "ivThumbnailNoInternet");
                    Bv3FS.qLLw0g(ivThumbnailNoInternet2);
                    this.njNibPNp.zigsCJW.setText(chatMessageDataModel.fileName);
                    this.njNibPNp.ca3iT.setText(this.itemView.getContext().getString(LksRT6.chat_shared_on, AppUtilKt.zPJpxWz(chatMessageDataModel.time)));
                    Context context2 = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    VVpVRy.MY3jR.C1237MY3jR.o2Yc6s8(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(Lx1jI.eLbhX59K(context2, false, false, 6, null), xbU7b.vo5p9AUA, null, 2, null).aB0u11(new ColorDrawable(0)).rjljd6i(), this.njNibPNp.dNE3s, null, 2, null).zDWsfFRp().gbFHS2(null, new MY3jR());
                }
            }
            this.njNibPNp.fdmP9GD.setOnTouchListener(new View.OnTouchListener() { // from class: f2.VI3TfJlk
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return SFMiYa.N1vNRFSd.mK94T(this.njNibPNp, view, motionEvent);
                }
            });
            TextView textView = this.njNibPNp.i2VlO;
            final SFMiYa sFMiYa = this.vo5p9AUA;
            textView.setOnClickListener(new View.OnClickListener() { // from class: f2.Gyx10a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SFMiYa.N1vNRFSd.eTQUrp(sFMiYa, chatMessageDataModel, view);
                }
            });
            RoundCornerImageView roundCornerImageView = this.njNibPNp.vskcqLTQ;
            final SFMiYa sFMiYa2 = this.vo5p9AUA;
            roundCornerImageView.setOnClickListener(new View.OnClickListener() { // from class: f2.NUIvmoc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SFMiYa.N1vNRFSd.nyeBEo(this.njNibPNp, sFMiYa2, chatMessageDataModel, view);
                }
            });
            if (chatMessageDataModel.downloadProgress == null) {
                this.njNibPNp.vo5p9AUA.setProgress(0);
                this.njNibPNp.vo5p9AUA.setShowProgressText(false);
                return;
            }
            ImageView imageGroupChatImageDown = this.njNibPNp.xINpNt2d;
            Intrinsics.checkNotNullExpressionValue(imageGroupChatImageDown, "imageGroupChatImageDown");
            Bv3FS.qLLw0g(imageGroupChatImageDown);
            CircleProgressBar circleProgressBar = this.njNibPNp.vo5p9AUA;
            Integer downloadProgress = chatMessageDataModel.downloadProgress;
            Intrinsics.checkNotNullExpressionValue(downloadProgress, "downloadProgress");
            circleProgressBar.setProgress(downloadProgress.intValue());
            this.njNibPNp.vo5p9AUA.setShowProgressText(true);
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements B7.RFQ3AA8 {
            public MY3jR() {
            }

            @Override // B7.RFQ3AA8
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
                if (drawable != null) {
                    N1vNRFSd.this.njNibPNp.vskcqLTQ.setImageDrawable(drawable);
                }
            }

            @Override // B7.RFQ3AA8
            public void onError(Exception exc) {
            }
        }
    }
}
