package com.google.firebase.crashlytics.d.k;

import com.google.firebase.crashlytics.d.g.o;
import com.google.firebase.crashlytics.d.i.v;
import com.google.firebase.crashlytics.d.i.w;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: CrashlyticsReportPersistence.java */
/* JADX INFO: loaded from: classes.dex */
public class g {
    private static final Charset g = Charset.forName("UTF-8");
    private static final int h = 15;
    private static final com.google.firebase.crashlytics.d.i.x.h i = new com.google.firebase.crashlytics.d.i.x.h();
    private static final Comparator<? super File> j = e.a();
    private static final FilenameFilter k = f.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicInteger f8506a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f8507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f8508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final File f8509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final File f8510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.firebase.crashlytics.d.m.e f8511f;

    public g(File file, com.google.firebase.crashlytics.d.m.e eVar) {
        File file2 = new File(file, "report-persistence");
        this.f8507b = new File(file2, "sessions");
        this.f8508c = new File(file2, "priority-reports");
        this.f8509d = new File(file2, "reports");
        this.f8510e = new File(file2, "native-reports");
        this.f8511f = eVar;
    }

    private static boolean A(File file) {
        return file.exists() || file.mkdirs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int B(File file, File file2) {
        return n(file.getName()).compareTo(n(file2.getName()));
    }

    private static File E(File file) throws IOException {
        if (A(file)) {
            return file;
        }
        throw new IOException("Could not create directory " + file);
    }

    private static String F(File file) throws IOException {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i2 = fileInputStream.read(bArr);
                if (i2 <= 0) {
                    String str = new String(byteArrayOutputStream.toByteArray(), g);
                    fileInputStream.close();
                    return str;
                }
                byteArrayOutputStream.write(bArr, 0, i2);
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable unused) {
                }
                throw th;
            }
        }
    }

    private static void G(File file) {
        if (file == null) {
            return;
        }
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                G(file2);
            }
        }
        file.delete();
    }

    private static List<File> H(List<File>... listArr) {
        for (List<File> list : listArr) {
            Collections.sort(list, j);
        }
        return f(listArr);
    }

    private static void I(File file, File file2, v.c cVar, String str) {
        try {
            com.google.firebase.crashlytics.d.i.x.h hVar = i;
            v vVarM = hVar.D(F(file)).m(cVar);
            E(file2);
            M(new File(file2, str), hVar.E(vVarM));
        } catch (IOException e2) {
            com.google.firebase.crashlytics.d.b.f().c("Could not synthesize final native report file for " + file, e2);
        }
    }

    private void J(File file, long j2) {
        boolean z;
        List<File> listP = p(file, k);
        if (listP.isEmpty()) {
            com.google.firebase.crashlytics.d.b.f().b("Session " + file.getName() + " has no events.");
            return;
        }
        Collections.sort(listP);
        ArrayList arrayList = new ArrayList();
        Iterator<File> it = listP.iterator();
        loop0: while (true) {
            z = false;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                File next = it.next();
                try {
                    arrayList.add(i.h(F(next)));
                    if (z || s(next.getName())) {
                        z = true;
                    }
                } catch (IOException e2) {
                    com.google.firebase.crashlytics.d.b.f().c("Could not add event to report for " + next, e2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            com.google.firebase.crashlytics.d.b.f().b("Could not parse event files for session " + file.getName());
            return;
        }
        String strF = null;
        File file2 = new File(file, "user");
        if (file2.isFile()) {
            try {
                strF = F(file2);
            } catch (IOException e3) {
                com.google.firebase.crashlytics.d.b.f().c("Could not read user ID file in " + file.getName(), e3);
            }
        }
        K(new File(file, "report"), z ? this.f8508c : this.f8509d, arrayList, j2, z, strF);
    }

    private static void K(File file, File file2, List<v.d.AbstractC0243d> list, long j2, boolean z, String str) {
        try {
            com.google.firebase.crashlytics.d.i.x.h hVar = i;
            v vVarL = hVar.D(F(file)).n(j2, z, str).l(w.b(list));
            v.d dVarJ = vVarL.j();
            if (dVarJ == null) {
                return;
            }
            E(file2);
            M(new File(file2, dVarJ.h()), hVar.E(vVarL));
        } catch (IOException e2) {
            com.google.firebase.crashlytics.d.b.f().c("Could not synthesize final report file for " + file, e2);
        }
    }

    private static int L(File file, int i2) {
        List<File> listP = p(file, c.a());
        Collections.sort(listP, d.a());
        return d(listP, i2);
    }

    private static void M(File file, String str) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), g);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable unused) {
            }
            throw th;
        }
    }

    private List<File> c(String str) {
        List<File> listO = o(this.f8507b, b.a(str));
        Collections.sort(listO, j);
        if (listO.size() <= 8) {
            return listO;
        }
        Iterator<File> it = listO.subList(8, listO.size()).iterator();
        while (it.hasNext()) {
            G(it.next());
        }
        return listO.subList(0, 8);
    }

    private static int d(List<File> list, int i2) {
        int size = list.size();
        for (File file : list) {
            if (size <= i2) {
                return size;
            }
            G(file);
            size--;
        }
        return size;
    }

    private void e() {
        int i2 = this.f8511f.a().a().f8533b;
        List<File> listM = m();
        int size = listM.size();
        if (size <= i2) {
            return;
        }
        Iterator<File> it = listM.subList(i2, size).iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
    }

    private static List<File> f(List<File>... listArr) {
        ArrayList arrayList = new ArrayList();
        int size = 0;
        for (List<File> list : listArr) {
            size += list.size();
        }
        arrayList.ensureCapacity(size);
        for (List<File> list2 : listArr) {
            arrayList.addAll(list2);
        }
        return arrayList;
    }

    private static String k(int i2, boolean z) {
        return "event" + String.format(Locale.US, "%010d", Integer.valueOf(i2)) + (z ? "_" : BuildConfig.FLAVOR);
    }

    private static List<File> l(File file) {
        return o(file, null);
    }

    private List<File> m() {
        return H(f(l(this.f8508c), l(this.f8510e)), l(this.f8509d));
    }

    private static String n(String str) {
        return str.substring(0, h);
    }

    private static List<File> o(File file, FileFilter fileFilter) {
        if (!file.isDirectory()) {
            return Collections.emptyList();
        }
        File[] fileArrListFiles = fileFilter == null ? file.listFiles() : file.listFiles(fileFilter);
        return fileArrListFiles != null ? Arrays.asList(fileArrListFiles) : Collections.emptyList();
    }

    private static List<File> p(File file, FilenameFilter filenameFilter) {
        if (!file.isDirectory()) {
            return Collections.emptyList();
        }
        File[] fileArrListFiles = filenameFilter == null ? file.listFiles() : file.listFiles(filenameFilter);
        return fileArrListFiles != null ? Arrays.asList(fileArrListFiles) : Collections.emptyList();
    }

    private File q(String str) {
        return new File(this.f8507b, str);
    }

    private static boolean s(String str) {
        return str.startsWith("event") && str.endsWith("_");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean t(File file, String str) {
        return str.startsWith("event") && !str.endsWith("_");
    }

    static /* synthetic */ boolean u(String str, File file) {
        return file.isDirectory() && !file.getName().equals(str);
    }

    public void C(v.d.AbstractC0243d abstractC0243d, String str, boolean z) {
        int i2 = this.f8511f.a().a().f8532a;
        File fileQ = q(str);
        try {
            M(new File(fileQ, k(this.f8506a.getAndIncrement(), z)), i.i(abstractC0243d));
        } catch (IOException e2) {
            com.google.firebase.crashlytics.d.b.f().c("Could not persist event for session " + str, e2);
        }
        L(fileQ, i2);
    }

    public void D(v vVar) {
        v.d dVarJ = vVar.j();
        if (dVarJ == null) {
            com.google.firebase.crashlytics.d.b.f().b("Could not get session for report");
            return;
        }
        String strH = dVarJ.h();
        try {
            File fileQ = q(strH);
            E(fileQ);
            M(new File(fileQ, "report"), i.E(vVar));
        } catch (IOException e2) {
            com.google.firebase.crashlytics.d.b.f().c("Could not persist report for session " + strH, e2);
        }
    }

    public void g() {
        Iterator<File> it = m().iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
    }

    public void h(String str) {
        FilenameFilter filenameFilterA = a.a(str);
        Iterator<File> it = f(p(this.f8508c, filenameFilterA), p(this.f8510e, filenameFilterA), p(this.f8509d, filenameFilterA)).iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
    }

    public void i(String str, long j2) {
        for (File file : c(str)) {
            com.google.firebase.crashlytics.d.b.f().b("Finalizing report for session " + file.getName());
            J(file, j2);
            G(file);
        }
        e();
    }

    public void j(String str, v.c cVar) {
        I(new File(q(str), "report"), this.f8510e, cVar, str);
    }

    public boolean r() {
        return !m().isEmpty();
    }

    public List<String> y() {
        List<File> listL = l(this.f8507b);
        Collections.sort(listL, j);
        ArrayList arrayList = new ArrayList();
        Iterator<File> it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getName());
        }
        return arrayList;
    }

    public List<o> z() {
        List<File> listM = m();
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(listM.size());
        for (File file : m()) {
            try {
                arrayList.add(o.a(i.D(F(file)), file.getName()));
            } catch (IOException e2) {
                com.google.firebase.crashlytics.d.b.f().c("Could not load report file " + file + "; deleting", e2);
                file.delete();
            }
        }
        return arrayList;
    }
}
