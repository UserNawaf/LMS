package com.example.learningmanagementsystem.Service;
import com.example.learningmanagementsystem.Model.Certification;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CertificationService {

    ArrayList<Certification> certifications = new ArrayList<>();

    // ---------- CRUD ----------

    public ArrayList<Certification> getCertifications() {
        return certifications;
    }

    public void addCertification(Certification certification) {
        certifications.add(certification);
    }

    public boolean updateCertification(String id, Certification certification) {
        for (int i = 0; i < certifications.size(); i++) {
            if (certifications.get(i).getId().equals(id)) {
                certifications.set(i, certification);
                return true;
            }
        }
        return false;
    }

    public boolean deleteCertification(String id) {
        for (int i = 0; i < certifications.size(); i++) {
            if (certifications.get(i).getId().equals(id)) {
                certifications.remove(i);
                return true;
            }
        }
        return false;
    }

    // ---------- Logic endpoints ----------

    // 1) get certifications of a student
    public ArrayList<Certification> getByStudent(String studentName) {
        ArrayList<Certification> result = new ArrayList<>();
        for (Certification c : certifications) {
            if (c.getStudentName().equalsIgnoreCase(studentName)) {
                result.add(c);
            }
        }
        return result;
    }

    // 2) get active certifications
    public ArrayList<Certification> getActive() {
        ArrayList<Certification> result = new ArrayList<>();
        for (Certification c : certifications) {
            if (c.getStatus().equals("active")) {
                result.add(c);
            }
        }
        return result;
    }

    // 3) revoke certification
    public boolean revoke(String id) {
        for (Certification c : certifications) {
            if (c.getId().equals(id)) {
                c.setStatus("revoked");
                return true;
            }
        }
        return false;
    }

    // 4) renew certification: add one year to expiry date
    public boolean renew(String id) {
        for (Certification c : certifications) {
            if (c.getId().equals(id)) {
                c.setExpiryDate(c.getExpiryDate().plusYears(1));
                return true;
            }
        }
        return false;
    }
}