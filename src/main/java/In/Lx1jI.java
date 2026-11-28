package In;

import En.ItemData;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Lx1jI {
    public static final Lx1jI eszJ2B0a = new Lx1jI();
    public static final List aXYSYCVY = CollectionsKt.listOf((Object[]) new String[]{SFConstants.AUDIO_MUTE, "pause", "vh_attached_to_window", "ended", "play_count", "start_time", "video_current_pos", "is_mrc_compliant"});

    public final void aXYSYCVY(ItemData item) {
        Intrinsics.checkNotNullParameter(item, "item");
        item.getUiState().oZ7qYn(SFConstants.AUDIO_MUTE, true);
        item.getUiState().oZ7qYn("pause", false);
        item.getUiState().oZ7qYn("vh_attached_to_window", false);
        item.getUiState().oZ7qYn("ended", false);
        item.getUiState().osx7Pl0E("play_count", 0);
        item.getUiState().osx7Pl0E("start_time", 0);
        item.getUiState().osx7Pl0E("video_current_pos", 0);
        item.getUiState().oZ7qYn("is_mrc_compliant", false);
    }

    public final void eszJ2B0a(ItemData from, ItemData to2) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to2, "to");
        for (String str : aXYSYCVY) {
            JsonElement jsonElementAXYSYCVY = from.getUiState().aXYSYCVY(str);
            if (jsonElementAXYSYCVY != null) {
                to2.getUiState().zPJpxWz(str, jsonElementAXYSYCVY);
            }
        }
    }
}
