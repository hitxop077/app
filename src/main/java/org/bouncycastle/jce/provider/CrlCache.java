package org.bouncycastle.jce.provider;

import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URLConnection;
import java.security.cert.CRL;
import java.security.cert.CRLException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509CRL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import javax.naming.NamingException;
import javax.naming.directory.InitialDirContext;
import p335ks.Bv3FS;
import wt.Gyx10a;
import wt.LNd998w;
import wt.VI3TfJlk;

/* JADX INFO: loaded from: classes5.dex */
class CrlCache {
    private static final int DEFAULT_TIMEOUT = 15000;
    private static Map<URI, WeakReference<Bv3FS>> cache = Collections.synchronizedMap(new WeakHashMap());

    public static class LocalCRLStore<T extends CRL> implements Bv3FS, Iterable {
        private Collection<CRL> _local;

        public LocalCRLStore(Gyx10a gyx10a) {
            this._local = new ArrayList(gyx10a.getMatches(null));
        }

        @Override // p335ks.Bv3FS, wt.Gyx10a
        public Collection getMatches(VI3TfJlk vI3TfJlk) {
            if (vI3TfJlk == null) {
                return new ArrayList(this._local);
            }
            ArrayList arrayList = new ArrayList();
            for (CRL crl : this._local) {
                if (vI3TfJlk.match(crl)) {
                    arrayList.add(crl);
                }
            }
            return arrayList;
        }

        @Override // java.lang.Iterable
        public Iterator<CRL> iterator() {
            return getMatches(null).iterator();
        }
    }

    public static synchronized Bv3FS getCrl(CertificateFactory certificateFactory, Date date, URI uri) throws IOException, CRLException {
        try {
            WeakReference<Bv3FS> weakReference = cache.get(uri);
            Bv3FS bv3FS = weakReference != null ? weakReference.get() : null;
            if (bv3FS != null) {
                Iterator it2 = bv3FS.getMatches(null).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        return bv3FS;
                    }
                    Date nextUpdate = ((X509CRL) it2.next()).getNextUpdate();
                    if (nextUpdate != null && nextUpdate.before(date)) {
                        break;
                    }
                }
            }
            LocalCRLStore localCRLStore = new LocalCRLStore(new LNd998w(uri.getScheme().equals("ldap") ? getCrlsFromLDAP(certificateFactory, uri) : getCrls(certificateFactory, uri)));
            cache.put(uri, new WeakReference<>(localCRLStore));
            return localCRLStore;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static Collection getCrls(CertificateFactory certificateFactory, URI uri) throws IOException, CRLException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(uri.toURL().openConnection()));
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(15000);
        InputStream inputStream = httpURLConnection.getInputStream();
        Collection<? extends CRL> collectionGenerateCRLs = certificateFactory.generateCRLs(inputStream);
        inputStream.close();
        return collectionGenerateCRLs;
    }

    private static Collection getCrlsFromLDAP(CertificateFactory certificateFactory, URI uri) throws IOException, CRLException {
        Hashtable hashtable = new Hashtable();
        hashtable.put("java.naming.factory.initial", "com.sun.jndi.ldap.LdapCtxFactory");
        hashtable.put("java.naming.provider.url", uri.toString());
        try {
            byte[] bArr = (byte[]) new InitialDirContext(hashtable).getAttributes("").get("certificateRevocationList;binary").get();
            if (bArr != null && bArr.length != 0) {
                return certificateFactory.generateCRLs(new ByteArrayInputStream(bArr));
            }
            throw new CRLException("no CRL returned from: " + uri);
        } catch (NamingException e10) {
            throw new CRLException("issue connecting to: " + uri.toString(), e10);
        }
    }
}
