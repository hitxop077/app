package net.one97.paytm.locale.storage;

import Ac.RFQ3AA8;
import p497q7.IJQvNt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class LocaleDBContract {
    public static final int BENGALI = 5;
    public static final String DEFAULT_LANG_ID = "en";
    public static final String DEFAULT_SERVICE_ID = "AndroidProd";
    public static final int ENGLISH = 0;
    public static final int GUJARATI = 2;
    public static final int HINDI = 1;
    public static final int HINGLISH = 12;
    public static final int KANNADA = 7;
    public static final int MALAYALAM = 8;
    public static final int MARATHI = 3;
    public static final int ODIA = 10;
    public static final int PUNJABI = 9;
    public static final int TAMIL = 6;
    public static final int TELUGU = 4;
    private static String TEXT = " TEXT, ";

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public class BaseTable {
        public static final String KEY = "key_name";
        public static final String MESSAGE = "message";
        public static final String SERVICE_ID = "service_id";
        public static final String _ID = "id";

        public BaseTable() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public final class TABLE_BENGALI extends BaseTable {
        public static final String INDEX = "be_titles";
        public static final String TABLE_NAME = "bengali";

        public TABLE_BENGALI() {
            super();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public final class TABLE_ENGLISH extends BaseTable {
        public static final String INDEX = "en_titles";
        public static final String TABLE_NAME = "english";

        public TABLE_ENGLISH() {
            super();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public final class TABLE_GUJARATI extends BaseTable {
        public static final String INDEX = "gu_titles";
        public static final String TABLE_NAME = "gujarati";

        public TABLE_GUJARATI() {
            super();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public final class TABLE_HINDI extends BaseTable {
        public static final String INDEX = "hi_titles";
        public static final String TABLE_NAME = "hindi";

        public TABLE_HINDI() {
            super();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public final class TABLE_HINGLISH extends BaseTable {
        public static final String INDEX = "hig_titles";
        public static final String TABLE_NAME = "hinglish";

        public TABLE_HINGLISH() {
            super();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public final class TABLE_KANNADA extends BaseTable {
        public static final String INDEX = "ka_titles";
        public static final String TABLE_NAME = "kannada";

        public TABLE_KANNADA() {
            super();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public final class TABLE_LOCALE_DB_REFRESH extends BaseTable {
        public static final String LANG_ID = "lang_id";
        public static final String LAST_UPDATE_TIMESTAMP = "last_update_timestamp";
        public static final String TABLE_NAME = "locale_db_refresh";

        public TABLE_LOCALE_DB_REFRESH() {
            super();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public final class TABLE_MALAYALAM extends BaseTable {
        public static final String INDEX = "mal_titles";
        public static final String TABLE_NAME = "malayalam";

        public TABLE_MALAYALAM() {
            super();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public final class TABLE_MARATHI extends BaseTable {
        public static final String INDEX = "mar_titles";
        public static final String TABLE_NAME = "marathi";

        public TABLE_MARATHI() {
            super();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public final class TABLE_ODIA extends BaseTable {
        public static final String INDEX = "od_titles";
        public static final String TABLE_NAME = "odia";

        public TABLE_ODIA() {
            super();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public final class TABLE_PUNJABI extends BaseTable {
        public static final String INDEX = "pu_titles";
        public static final String TABLE_NAME = "punjabi";

        public TABLE_PUNJABI() {
            super();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public final class TABLE_TAMIL extends BaseTable {
        public static final String INDEX = "ta_titles";
        public static final String TABLE_NAME = "tamil";

        public TABLE_TAMIL() {
            super();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public final class TABLE_TELUGU extends BaseTable {
        public static final String INDEX = "te_titles";
        public static final String TABLE_NAME = "telugu";

        public TABLE_TELUGU() {
            super();
        }
    }

    public static String LocaleToLangColumnName(String str) {
        return IJQvNt.aXYSYCVY(str) ? str : str.replace(RFQ3AA8.GTM_CONSTANTS_SEPERATER, "_");
    }

    public static String SQL_CREATE_DB_REFRESH_TABLE() {
        return "CREATE TABLE locale_db_refresh (id INTEGER PRIMARY KEY, lang_id TEXT DEFAULT 'en' ,service_id TEXT DEFAULT 'AndroidProd' ,last_update_timestamp INTEGER DEFAULT " + System.currentTimeMillis() + " ,UNIQUE (" + TABLE_LOCALE_DB_REFRESH.LANG_ID + ", " + BaseTable.SERVICE_ID + ") ON CONFLICT REPLACE )";
    }

    public static String SQL_CREATE_LOCALE_TABLE_INDEX(int i10) {
        return "CREATE INDEX " + getTableIndex(i10) + " ON " + getTableName(i10) + " (" + BaseTable.KEY + ")";
    }

    public static String SQL_CREATE_TABLE(int i10) {
        return "CREATE TABLE " + getTableName(i10) + " (id INTEGER PRIMARY KEY, " + BaseTable.KEY + TEXT + "message" + TEXT + BaseTable.SERVICE_ID + " TEXT DEFAULT '" + DEFAULT_SERVICE_ID + "' ,UNIQUE (" + BaseTable.KEY + ", " + BaseTable.SERVICE_ID + ") ON CONFLICT REPLACE )";
    }

    public static String SQL_CREATE_TEMP_TABLE(int i10) {
        return "CREATE TABLE " + getTempTableName(i10) + " (id INTEGER PRIMARY KEY, " + BaseTable.KEY + TEXT + "message" + TEXT + "UNIQUE (" + BaseTable.KEY + ") ON CONFLICT REPLACE )";
    }

    public static String SQL_DROP_LOCALE_TABLE_INDEX(int i10) {
        return "DROP INDEX IF EXISTS " + getTableIndex(i10);
    }

    public static int getLanguageIdFromLocale(String str) {
        if (str == null || "en-in".startsWith(str)) {
            return 0;
        }
        if ("hi-in".startsWith(str)) {
            return 1;
        }
        if ("gu-in".startsWith(str)) {
            return 2;
        }
        if ("mr-in".startsWith(str)) {
            return 3;
        }
        if ("te-in".startsWith(str)) {
            return 4;
        }
        if ("bn-in".startsWith(str)) {
            return 5;
        }
        if ("ta-in".startsWith(str)) {
            return 6;
        }
        if ("kn-in".startsWith(str)) {
            return 7;
        }
        if ("ml-in".startsWith(str)) {
            return 8;
        }
        if ("pa-in".startsWith(str)) {
            return 9;
        }
        if ("or-in".startsWith(str)) {
            return 10;
        }
        return "hi_Latn-in".startsWith(str) ? 12 : 0;
    }

    public static String getTableIndex(int i10) {
        switch (i10) {
            case 1:
                return TABLE_HINDI.INDEX;
            case 2:
                return TABLE_GUJARATI.INDEX;
            case 3:
                return TABLE_MARATHI.INDEX;
            case 4:
                return TABLE_TELUGU.INDEX;
            case 5:
                return TABLE_BENGALI.INDEX;
            case 6:
                return TABLE_TAMIL.INDEX;
            case 7:
                return TABLE_KANNADA.INDEX;
            case 8:
                return TABLE_MALAYALAM.INDEX;
            case 9:
                return TABLE_PUNJABI.INDEX;
            case 10:
                return TABLE_ODIA.INDEX;
            case 11:
            default:
                return TABLE_ENGLISH.INDEX;
            case 12:
                return TABLE_HINGLISH.INDEX;
        }
    }

    public static String getTableName(int i10) {
        switch (i10) {
            case 1:
                return TABLE_HINDI.TABLE_NAME;
            case 2:
                return TABLE_GUJARATI.TABLE_NAME;
            case 3:
                return TABLE_MARATHI.TABLE_NAME;
            case 4:
                return TABLE_TELUGU.TABLE_NAME;
            case 5:
                return TABLE_BENGALI.TABLE_NAME;
            case 6:
                return TABLE_TAMIL.TABLE_NAME;
            case 7:
                return TABLE_KANNADA.TABLE_NAME;
            case 8:
                return TABLE_MALAYALAM.TABLE_NAME;
            case 9:
                return TABLE_PUNJABI.TABLE_NAME;
            case 10:
                return TABLE_ODIA.TABLE_NAME;
            case 11:
            default:
                return TABLE_ENGLISH.TABLE_NAME;
            case 12:
                return TABLE_HINGLISH.TABLE_NAME;
        }
    }

    public static String getTempTableName(int i10) {
        switch (i10) {
            case 0:
                return TABLE_ENGLISH.TABLE_NAME + "_temp";
            case 1:
                return TABLE_HINDI.TABLE_NAME + "_temp";
            case 2:
                return TABLE_GUJARATI.TABLE_NAME + "_temp";
            case 3:
                return TABLE_MARATHI.TABLE_NAME + "_temp";
            case 4:
                return TABLE_TELUGU.TABLE_NAME + "_temp";
            case 5:
                return TABLE_BENGALI.TABLE_NAME + "_temp";
            case 6:
                return TABLE_TAMIL.TABLE_NAME + "_temp";
            case 7:
                return TABLE_KANNADA.TABLE_NAME + "_temp";
            case 8:
                return TABLE_MALAYALAM.TABLE_NAME + "_temp";
            case 9:
                return TABLE_PUNJABI.TABLE_NAME + "_temp";
            case 10:
                return TABLE_ODIA.TABLE_NAME + "_temp";
            case 11:
            default:
                return TABLE_ENGLISH.TABLE_NAME + "_temp";
            case 12:
                return TABLE_HINGLISH.TABLE_NAME + "_temp";
        }
    }

    public static boolean isIndexingEnabled() {
        return true;
    }
}
