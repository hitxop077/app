package com.paytm.sprint.sdk.network;

import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005J\u0016\u0010\n\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u0016\u0010\f\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u0016\u0010\r\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005¨\u0006\u000e"}, d2 = {"Lcom/paytm/sprint/sdk/network/DomainMatcher;", "", "<init>", "()V", "extractDomain", "", "url", "matchesRegex", "", "pattern", "matchesContains", CJRConstants.KEY_DOMAIN, "matchesExact", "matchesDomain", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DomainMatcher {
    public static final int $stable = 0;
    public static final DomainMatcher INSTANCE = new DomainMatcher();

    private DomainMatcher() {
    }

    public final String extractDomain(String url) {
        List<String> groupValues;
        String str;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            MatchResult matchResultFind$default = Regex.find$default(new Regex("^https?://([^/?#]+)", RegexOption.IGNORE_CASE), url, 0, 2, null);
            if (matchResultFind$default != null && (groupValues = matchResultFind$default.getGroupValues()) != null && (str = groupValues.get(1)) != null) {
                String lowerCase = str.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                return lowerCase;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final boolean matchesContains(String url, String domain) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(domain, "domain");
        return StringsKt.contains((CharSequence) url, (CharSequence) domain, true);
    }

    public final boolean matchesDomain(String url, String domain) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(domain, "domain");
        String strExtractDomain = extractDomain(url);
        if (strExtractDomain == null) {
            return false;
        }
        return StringsKt.contains((CharSequence) strExtractDomain, (CharSequence) domain, true);
    }

    public final boolean matchesExact(String url, String domain) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(domain, "domain");
        return StringsKt.equals(url, domain, true);
    }

    public final boolean matchesRegex(String url, String pattern) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        try {
            return new Regex(pattern).matches(url);
        } catch (Exception unused) {
            return false;
        }
    }
}
