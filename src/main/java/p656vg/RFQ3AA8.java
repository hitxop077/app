package p656vg;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static final List aXYSYCVY = CollectionsKt.listOf((Object[]) new MY3jR[]{new MY3jR("card.upsConsentShort", SetsKt.setOf("more")), new MY3jR("card.upsConsentExpanded", SetsKt.emptySet()), new MY3jR("card.creditConsentMarkup", SetsKt.setOf("tnc")), new MY3jR("card.footerMarkup", SetsKt.setOf((Object[]) new String[]{"terms", "privacy"}))});
    public static final int eLbhX59K = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final Set aXYSYCVY;
        public final String eszJ2B0a;

        public MY3jR(String jsonPath, Set requiredAnchors) {
            Intrinsics.checkNotNullParameter(jsonPath, "jsonPath");
            Intrinsics.checkNotNullParameter(requiredAnchors, "requiredAnchors");
            this.eszJ2B0a = jsonPath;
            this.aXYSYCVY = requiredAnchors;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "FieldRule(jsonPath=" + this.eszJ2B0a + ", requiredAnchors=" + this.aXYSYCVY + ")";
        }
    }

    public final String aXYSYCVY(String content, String profile) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(profile, "profile");
        String string = StringsKt.trim((CharSequence) content).toString();
        if (string.length() == 0) {
            return content;
        }
        if (!Intrinsics.areEqual(profile, "ups_short")) {
            return Intrinsics.areEqual(profile, "ups_expanded") ? eLbhX59K(string) : content;
        }
        if (eszJ2B0a(string, "more")) {
            return string;
        }
        if (!StringsKt.endsWith(string, "More", true)) {
            return string + " <a href=\"more\">More</a>";
        }
        return StringsKt.trimEnd((CharSequence) StringsKt.dropLast(string, 4)).toString() + " <a href=\"more\">More</a>";
    }

    public final String eLbhX59K(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        RegexOption regexOption = RegexOption.IGNORE_CASE;
        return StringsKt.trimEnd((CharSequence) new Regex("\\s+Less\\s*$", regexOption).replace(new Regex("\\s*<a\\s+[^>]*href\\s*=\\s*[\"']less[\"'][^>]*>.*?</a>\\s*", regexOption).replace(content, " "), "")).toString();
    }

    public final boolean eszJ2B0a(String markup, String href) {
        Intrinsics.checkNotNullParameter(markup, "markup");
        Intrinsics.checkNotNullParameter(href, "href");
        List listListOf = CollectionsKt.listOf((Object[]) new Regex[]{new Regex("<a\\s+[^>]*href\\s*=\\s*[\"']" + href + "[\"']", RegexOption.IGNORE_CASE), new Regex("\\[" + href + "\\]\\([^)]+\\)")});
        if ((listListOf instanceof Collection) && listListOf.isEmpty()) {
            return false;
        }
        Iterator it2 = listListOf.iterator();
        while (it2.hasNext()) {
            if (((Regex) it2.next()).containsMatchIn(markup)) {
                return true;
            }
        }
        return false;
    }
}
