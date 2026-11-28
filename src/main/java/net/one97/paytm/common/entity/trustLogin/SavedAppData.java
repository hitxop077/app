package net.one97.paytm.common.entity.trustLogin;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class SavedAppData implements Serializable {
    ArrayList<BuildDataList> data;

    /* JADX INFO: compiled from: Obfuscated */
    public class AppData implements Serializable {
        String app_client_id;
        String app_name;
        String app_package_name;
        String sha1_signature;
        String sha256_signature;

        public AppData() {
        }

        public String getApp_client_id() {
            return this.app_client_id;
        }

        public String getApp_name() {
            return this.app_name;
        }

        public String getApp_package_name() {
            return this.app_package_name;
        }

        public String getSha1_signature() {
            return this.sha1_signature;
        }

        public String getSha256_signature() {
            return this.sha256_signature;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class BuildDataList implements Serializable {
        ArrayList<AppData> app_data;
        String build_variant;

        public BuildDataList() {
        }

        public ArrayList<AppData> getApp_data() {
            return this.app_data;
        }

        public String getBuildvariant() {
            return this.build_variant;
        }
    }

    public ArrayList<BuildDataList> getData() {
        return this.data;
    }
}
