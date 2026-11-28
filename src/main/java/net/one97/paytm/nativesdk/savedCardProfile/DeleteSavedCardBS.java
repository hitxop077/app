package net.one97.paytm.nativesdk.savedCardProfile;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001+B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020%H\u0016J\u0012\u0010&\u001a\u00020%2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\n\u0010)\u001a\u00020%*\u00020\u001dJ\u0006\u0010*\u001a\u00020%R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u000eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006,"}, d2 = {"Lnet/one97/paytm/nativesdk/savedCardProfile/DeleteSavedCardBS;", "Lnet/one97/paytm/nativesdk/savedCardProfile/BaseSettingBottomSheet;", "Landroid/view/View$OnClickListener;", "cardId", "", "listener", "Lnet/one97/paytm/nativesdk/savedCardProfile/DeleteSavedCardBS$DeleteCardListener;", "<init>", "(Ljava/lang/String;Lnet/one97/paytm/nativesdk/savedCardProfile/DeleteSavedCardBS$DeleteCardListener;)V", "getCardId", "()Ljava/lang/String;", "getListener", "()Lnet/one97/paytm/nativesdk/savedCardProfile/DeleteSavedCardBS$DeleteCardListener;", "tvDeleteCardCancel", "Landroid/widget/TextView;", "getTvDeleteCardCancel", "()Landroid/widget/TextView;", "setTvDeleteCardCancel", "(Landroid/widget/TextView;)V", "tvDeleteCardProceed", "getTvDeleteCardProceed", "setTvDeleteCardProceed", "group", "Landroidx/constraintlayout/widget/Group;", "getGroup", "()Landroidx/constraintlayout/widget/Group;", "setGroup", "(Landroidx/constraintlayout/widget/Group;)V", "lottiLoader", "Lcom/airbnb/lottie/LottieAnimationView;", "getLottiLoader", "()Lcom/airbnb/lottie/LottieAnimationView;", "setLottiLoader", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "getLayoutId", "", "initView", "", "onClick", "v", "Landroid/view/View;", "startAnimation", "stopAnimation", "DeleteCardListener", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeleteSavedCardBS extends BaseSettingBottomSheet implements View.OnClickListener {
    public static final int $stable = 8;
    private final String cardId;
    public Group group;
    private final DeleteCardListener listener;
    public LottieAnimationView lottiLoader;
    public TextView tvDeleteCardCancel;
    public TextView tvDeleteCardProceed;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/savedCardProfile/DeleteSavedCardBS$DeleteCardListener;", "", "onDeleteCardProceed", "", "cardId", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface DeleteCardListener {
        void onDeleteCardProceed(String cardId);
    }

    public DeleteSavedCardBS(String cardId, DeleteCardListener listener) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.cardId = cardId;
        this.listener = listener;
    }

    public final String getCardId() {
        return this.cardId;
    }

    public final Group getGroup() {
        Group group = this.group;
        if (group != null) {
            return group;
        }
        Intrinsics.throwUninitializedPropertyAccessException("group");
        return null;
    }

    @Override // net.one97.paytm.nativesdk.savedCardProfile.BaseSettingBottomSheet
    public int getLayoutId() {
        return R.layout.dialog_delete_saved_card;
    }

    public final DeleteCardListener getListener() {
        return this.listener;
    }

    public final LottieAnimationView getLottiLoader() {
        LottieAnimationView lottieAnimationView = this.lottiLoader;
        if (lottieAnimationView != null) {
            return lottieAnimationView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("lottiLoader");
        return null;
    }

    public final TextView getTvDeleteCardCancel() {
        TextView textView = this.tvDeleteCardCancel;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvDeleteCardCancel");
        return null;
    }

    public final TextView getTvDeleteCardProceed() {
        TextView textView = this.tvDeleteCardProceed;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tvDeleteCardProceed");
        return null;
    }

    @Override // net.one97.paytm.nativesdk.savedCardProfile.BaseSettingBottomSheet
    public void initView() {
        setTvDeleteCardCancel((TextView) getMView().findViewById(R.id.tvDeleteCardCancel));
        setTvDeleteCardProceed((TextView) getMView().findViewById(R.id.tvDeleteCardProceed));
        setGroup((Group) getMView().findViewById(R.id.grp_delete_confirmation));
        setLottiLoader((LottieAnimationView) getMView().findViewById(R.id.ltv_loading));
        getGroup().setVisibility(0);
        getLottiLoader().setVisibility(8);
        getTvDeleteCardCancel().setOnClickListener(this);
        getTvDeleteCardProceed().setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        if (v10 != null) {
            int id2 = v10.getId();
            if (id2 == R.id.tvDeleteCardCancel) {
                dismiss();
                return;
            }
            if (id2 == R.id.tvDeleteCardProceed) {
                Group group = getGroup();
                if (group != null) {
                    group.setVisibility(8);
                }
                LottieAnimationView lottiLoader = getLottiLoader();
                if (lottiLoader != null) {
                    startAnimation(lottiLoader);
                }
                DeleteCardListener deleteCardListener = this.listener;
                if (deleteCardListener != null) {
                    deleteCardListener.onDeleteCardProceed(this.cardId);
                }
            }
        }
    }

    public final void setGroup(Group group) {
        Intrinsics.checkNotNullParameter(group, "<set-?>");
        this.group = group;
    }

    public final void setLottiLoader(LottieAnimationView lottieAnimationView) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<set-?>");
        this.lottiLoader = lottieAnimationView;
    }

    public final void setTvDeleteCardCancel(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.tvDeleteCardCancel = textView;
    }

    public final void setTvDeleteCardProceed(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.tvDeleteCardProceed = textView;
    }

    public final void startAnimation(LottieAnimationView lottieAnimationView) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        lottieAnimationView.setVisibility(0);
        lottieAnimationView.setAnimation("Payments-Loader.json");
        lottieAnimationView.setRepeatCount(100);
        lottieAnimationView.playAnimation();
    }

    public final void stopAnimation() {
        LottieAnimationView lottiLoader = getLottiLoader();
        if (lottiLoader != null) {
            lottiLoader.setVisibility(8);
        }
        LottieAnimationView lottiLoader2 = getLottiLoader();
        if (lottiLoader2 != null) {
            lottiLoader2.pauseAnimation();
        }
    }
}
