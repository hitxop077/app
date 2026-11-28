package net.one97.storefront.view.viewholder.carousel;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\rH&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&¨\u0006\u0012"}, d2 = {"Lnet/one97/storefront/view/viewholder/carousel/CarouselVideoController;", "", "onVideoItemBecameVisible", "", "position", "", "videoHolder", "Lnet/one97/storefront/view/viewholder/carousel/CarouselVideoViewHolder;", "onVideoItemBecameHidden", "onVideoStartedPlaying", "onVideoStoppedPlaying", "onVideoCompleted", "shouldVideoAutoPlay", "", "isCarouselActive", "pauseAutoScroll", "resumeAutoScroll", "onCarouselScrolled", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CarouselVideoController {
    boolean isCarouselActive();

    void onCarouselScrolled();

    void onVideoCompleted(int position);

    void onVideoItemBecameHidden(int position, CarouselVideoViewHolder videoHolder);

    void onVideoItemBecameVisible(int position, CarouselVideoViewHolder videoHolder);

    void onVideoStartedPlaying(int position);

    void onVideoStoppedPlaying(int position);

    void pauseAutoScroll();

    void resumeAutoScroll();

    boolean shouldVideoAutoPlay();
}
