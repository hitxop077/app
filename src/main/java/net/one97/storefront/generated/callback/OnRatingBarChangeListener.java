package net.one97.storefront.generated.callback;

import android.widget.RatingBar;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class OnRatingBarChangeListener implements RatingBar.OnRatingBarChangeListener {
    final Listener mListener;
    final int mSourceId;

    /* JADX INFO: compiled from: Obfuscated */
    public interface Listener {
        void _internalCallbackOnRatingChanged(int i10, RatingBar ratingBar, float f10, boolean z10);
    }

    public OnRatingBarChangeListener(Listener listener, int i10) {
        this.mListener = listener;
        this.mSourceId = i10;
    }

    @Override // android.widget.RatingBar.OnRatingBarChangeListener
    public void onRatingChanged(RatingBar ratingBar, float f10, boolean z10) {
        this.mListener._internalCallbackOnRatingChanged(this.mSourceId, ratingBar, f10, z10);
    }
}
