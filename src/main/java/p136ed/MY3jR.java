package p136ed;

import android.app.Activity;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface MY3jR {

    /* JADX INFO: renamed from: ed.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public enum EnumC1348MY3jR {
        AuthActivity,
        WebViewActivity;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<EnumC1348MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    void eszJ2B0a(Activity activity);

    Map getActivityMap();
}
