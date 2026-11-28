package hby71;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ui8rywy.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class SFMiYa {
    public static final MY3jR dUI84 = new MY3jR(null);
    public Long aXYSYCVY;
    public UUID eLbhX59K;
    public final Long eszJ2B0a;
    public Long ivfTYNl;
    public VI3TfJlk osx7Pl0E;
    public int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SFMiYa aXYSYCVY() {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(O5Z56VT6.q1ORKN());
            long j10 = defaultSharedPreferences.getLong("com.facebook.appevents.SessionInfo.sessionStartTime", 0L);
            long j11 = defaultSharedPreferences.getLong("com.facebook.appevents.SessionInfo.sessionEndTime", 0L);
            String string = defaultSharedPreferences.getString("com.facebook.appevents.SessionInfo.sessionId", null);
            if (j10 == 0 || j11 == 0 || string == null) {
                return null;
            }
            SFMiYa sFMiYa = new SFMiYa(Long.valueOf(j10), Long.valueOf(j11), null, 4, null);
            sFMiYa.zDWsfFRp = defaultSharedPreferences.getInt("com.facebook.appevents.SessionInfo.interruptionCount", 0);
            sFMiYa.q1ORKN(VI3TfJlk.eLbhX59K.aXYSYCVY());
            sFMiYa.rjljd6i(Long.valueOf(System.currentTimeMillis()));
            UUID uuidFromString = UUID.fromString(string);
            Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(sessionIDStr)");
            sFMiYa.zPJpxWz(uuidFromString);
            return sFMiYa;
        }

        public final void eszJ2B0a() {
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(O5Z56VT6.q1ORKN()).edit();
            editorEdit.remove("com.facebook.appevents.SessionInfo.sessionStartTime");
            editorEdit.remove("com.facebook.appevents.SessionInfo.sessionEndTime");
            editorEdit.remove("com.facebook.appevents.SessionInfo.interruptionCount");
            editorEdit.remove("com.facebook.appevents.SessionInfo.sessionId");
            editorEdit.apply();
            VI3TfJlk.eLbhX59K.eszJ2B0a();
        }

        public MY3jR() {
        }
    }

    public SFMiYa(Long l10, Long l11, UUID sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.eszJ2B0a = l10;
        this.aXYSYCVY = l11;
        this.eLbhX59K = sessionId;
    }

    public final Long aXYSYCVY() {
        Long l10 = this.ivfTYNl;
        if (l10 == null) {
            return 0L;
        }
        return l10;
    }

    public final VI3TfJlk dUI84() {
        return this.osx7Pl0E;
    }

    public final int eLbhX59K() {
        return this.zDWsfFRp;
    }

    public final Long ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final void oZ7qYn() {
        this.zDWsfFRp++;
    }

    public final long osx7Pl0E() {
        Long l10;
        if (this.eszJ2B0a == null || (l10 = this.aXYSYCVY) == null) {
            return 0L;
        }
        if (l10 != null) {
            return l10.longValue() - this.eszJ2B0a.longValue();
        }
        throw new IllegalStateException("Required value was null.");
    }

    public final void q1ORKN(VI3TfJlk vI3TfJlk) {
        this.osx7Pl0E = vI3TfJlk;
    }

    public final void qLLw0g(Long l10) {
        this.aXYSYCVY = l10;
    }

    public final void rjljd6i(Long l10) {
        this.ivfTYNl = l10;
    }

    public final void uTIfLNK0() {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(O5Z56VT6.q1ORKN()).edit();
        Long l10 = this.eszJ2B0a;
        editorEdit.putLong("com.facebook.appevents.SessionInfo.sessionStartTime", l10 == null ? 0L : l10.longValue());
        Long l11 = this.aXYSYCVY;
        editorEdit.putLong("com.facebook.appevents.SessionInfo.sessionEndTime", l11 != null ? l11.longValue() : 0L);
        editorEdit.putInt("com.facebook.appevents.SessionInfo.interruptionCount", this.zDWsfFRp);
        editorEdit.putString("com.facebook.appevents.SessionInfo.sessionId", this.eLbhX59K.toString());
        editorEdit.apply();
        VI3TfJlk vI3TfJlk = this.osx7Pl0E;
        if (vI3TfJlk == null || vI3TfJlk == null) {
            return;
        }
        vI3TfJlk.eszJ2B0a();
    }

    public final UUID zDWsfFRp() {
        return this.eLbhX59K;
    }

    public final void zPJpxWz(UUID uuid) {
        Intrinsics.checkNotNullParameter(uuid, "<set-?>");
        this.eLbhX59K = uuid;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SFMiYa(Long l10, Long l11, UUID uuid, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 4) != 0) {
            uuid = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(uuid, "randomUUID()");
        }
        this(l10, l11, uuid);
    }
}
