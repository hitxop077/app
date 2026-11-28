package com.travel.train.utils;

import com.travel.train.model.CJRTrainMessagingConfig;
import com.travel.train.model.CJRTrainRecentBooking;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class W7Cnq5 {
    public static String dUI84;
    public static String ivfTYNl;
    public static String oZ7qYn;
    public static String osx7Pl0E;
    public static CJRTrainRecentBooking rjljd6i;
    public static String zDWsfFRp;
    public static CJRTrainMessagingConfig zPJpxWz;
    public static final W7Cnq5 eszJ2B0a = new W7Cnq5();
    public static String aXYSYCVY = "td_landed";
    public static String eLbhX59K = "train_confirm_irctc_details_page";

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        V1;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    public static final String aXYSYCVY() {
        return dUI84;
    }

    public static final CJRTrainMessagingConfig dUI84() {
        return zPJpxWz;
    }

    public static final String eLbhX59K() {
        return ivfTYNl;
    }

    public static final String eszJ2B0a() {
        return aXYSYCVY;
    }

    public static final String ivfTYNl() {
        return zDWsfFRp;
    }

    public static final void mTWLV(CJRTrainMessagingConfig trainMessages) {
        Intrinsics.checkNotNullParameter(trainMessages, "trainMessages");
        zPJpxWz = trainMessages;
    }

    public static final String osx7Pl0E() {
        return osx7Pl0E;
    }

    public static final void q1ORKN(String journeyType) {
        Intrinsics.checkNotNullParameter(journeyType, "journeyType");
        ivfTYNl = journeyType;
    }

    public static final void qLLw0g(String isDynamicPricing) {
        Intrinsics.checkNotNullParameter(isDynamicPricing, "isDynamicPricing");
        dUI84 = isDynamicPricing;
    }

    public static final void rJCQt16(String userType) {
        Intrinsics.checkNotNullParameter(userType, "userType");
        oZ7qYn = userType;
    }

    public static final String rjljd6i() {
        return oZ7qYn;
    }

    public static final void uTIfLNK0(CJRTrainRecentBooking recentBookingResponse) {
        Intrinsics.checkNotNullParameter(recentBookingResponse, "recentBookingResponse");
        rjljd6i = recentBookingResponse;
    }

    public static final void uYRSwDm(String sourcePage) {
        Intrinsics.checkNotNullParameter(sourcePage, "sourcePage");
        zDWsfFRp = sourcePage;
    }

    public static final void yxejkub(String srpJourneyType) {
        Intrinsics.checkNotNullParameter(srpJourneyType, "srpJourneyType");
        osx7Pl0E = srpJourneyType;
    }

    public static final CJRTrainRecentBooking zDWsfFRp() {
        return rjljd6i;
    }

    public static final void zPJpxWz(String irctcBottomSheetSourcePage) {
        Intrinsics.checkNotNullParameter(irctcBottomSheetSourcePage, "irctcBottomSheetSourcePage");
        aXYSYCVY = irctcBottomSheetSourcePage;
    }

    public final String oZ7qYn() {
        return eLbhX59K;
    }
}
