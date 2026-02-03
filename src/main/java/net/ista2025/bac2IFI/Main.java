package net.ista2025.bac2IFI;

import java.time.LocalDate;

enum StatutFacture{
    NON_PAYEE,
    PARTIELLE,
    PAYEE
}

enum StatutPaiement{
    INITIE,
    EN_ATTENTE,
    TERMINE,
    ECHEC
}

// 1. creer la classe Etudiant
class Etudiant{
    // 2. creer les attributs
    private static int numeroOrdre;
    private static String matricule;
    private static String nomComplet;
    private static String numeroTelephone;
    private static String promotion;
    private static String filiere;

    // 3. creer le constructeur
    public Etudiant(int numeroOrdre, String matricule,
                    String nomComplet, String numeroTelephone,
                    String promotion, String filiere){
        this.numeroOrdre = numeroOrdre;
        this.matricule = matricule;
        this.nomComplet = nomComplet;
        this.numeroTelephone = numeroTelephone;
        this.promotion = promotion;
        this.filiere = filiere;
    }

    // 4.creer les getters et setters
    int getNumeroOrdre(){
        return numeroOrdre;
    }
    public void setNumeroOrdre(int numeroOrdre){
        this.numeroOrdre = numeroOrdre;
    }
    String getMatricule(){
        return matricule;
    }
    public void setMatricule(String matricule){
        this.matricule = matricule;
    }
    String getNomComplet(){
        return nomComplet;
    }
    public void setNomComplet(String nomComplet){
        this.nomComplet = nomComplet;
    }
    String getNumeroTelephone(){
        return numeroTelephone;
    }
    public void setNumeroTelephone(String numeroTelephone){
        this.numeroTelephone = numeroTelephone;
    }
    String getPromotion(){
        return promotion;
    }
    public void setPromotion(String promotion){
        this.promotion = promotion;
    }
    String getFiliere(){
        return  filiere;
    }
    public void setFiliere(String filiere){
        this.filiere = filiere;
    }

}

// 2. La classe Facture
class Facture{
    private static String id;
    private static String periode;
    private static double montantTotal;
    private static double montantPaye;
    private static StatutFacture statut;
    private static String etudiantId;

    public Facture(String id, String periode, double montantTotal,
                   double montantPaye, StatutFacture statut,
                   String etudiantId){
        this.id = id;
        this.periode = periode;
        this.montantTotal = montantTotal;
        this.montantPaye = 0;
        this.statut = StatutFacture.NON_PAYEE;
        this.etudiantId = etudiantId;
    }
    String getId(){
        return id;
    }
    public void setId(String id){
        this.id = id;
    }
    String getPeriode(){
        return periode;
    }
    public void setPeriode(String periode){
        this.periode = periode;
    }
    double getMontantTotal(){
        return montantTotal;
    }
    public void setMontantTotal(double montantTotal){
        this.montantTotal = montantTotal;
    }
    double getMontantPaye(){
        return montantPaye;
    }
    public void setMontantPaye(double montantPaye){
        this.montantPaye = montantPaye;
    }
    StatutFacture getStatut(){
        return statut;
    }
    public void setStatut(StatutFacture statut){
        this.statut = statut;
    }
    String getEtudiantId(){
        return etudiantId;
    }
    public void setEtudiantId(String etudiantId){
        this.etudiantId = etudiantId;
    }

    public void appliquerPaiement(double montant){
        this.montantPaye += montant;
        if (montant<=0){
            statut = StatutFacture.NON_PAYEE;
        }
        else if(montant<montantTotal){
            statut = StatutFacture.PARTIELLE;
        }
        else{
            statut = StatutFacture.PAYEE;
        }
    }
}

// 3. La classe Paiement
class Paiement{
    private static String id;
    private static LocalDate date;
    private static double montant;
    private static String methode;
    private static StatutPaiement statut;
    private static String referenceProvider;
    private static String factureId;

    public Paiement(String id, LocalDate date, double montant,
                    String methode, StatutPaiement statut,
                    String referenceProvider, String factureId){
        this.id = id;
        this.date = LocalDate.now();
        this.montant = montant;
        this.methode = methode;
        this.statut = StatutPaiement.INITIE;
        this.referenceProvider = referenceProvider;
        this.factureId = factureId;
    }

    public static LocalDate getDate() {
        return date;
    }
    public static void setDate(LocalDate date) {
        Paiement.date = date;
    }

    public static double getMontant() {
        return montant;
    }

    public static void setMontant(double montant) {
        Paiement.montant = montant;
    }

    public static String getMethode() {
        return methode;
    }

    public static void setMethode(String methode) {
        Paiement.methode = methode;
    }

    public static StatutPaiement getStatut() {
        return StatutPaiement.INITIE;
    }

    public static void setStatut(String statut) {
        Paiement.statut = StatutPaiement.INITIE;
    }

    public static String getReferenceProvider() {
        return referenceProvider;
    }

    public static void setReferenceProvider(String referenceProvider) {
        Paiement.referenceProvider = referenceProvider;
    }

    public static String getFactureId() {
        return factureId;
    }

    public static void setFactureId(String factureId) {
        Paiement.factureId = factureId;
    }

    public static String getId() {
        return id;
    }

    public static void setId(String id) {
        Paiement.id = id;
    }
}

// DTO & interface
// Data Transfer Object
// Clean Architecture
class PaymentRequest{
    private static String paiementId;
    private static double montant;
    private static String compte;

    public PaymentRequest(String paiementId, double montant,
                          String compte){
        PaymentRequest.paiementId = paiementId;
        PaymentRequest.montant = montant;
        PaymentRequest.compte = compte;
    }

    public static String getPaiementId() {
        return paiementId;
    }

    public static void setPaiementId(String paiementId) {
        PaymentRequest.paiementId = paiementId;
    }

    public static double getMontant() {
        return montant;
    }

    public static void setMontant(double montant) {
        PaymentRequest.montant = montant;
    }

    public static String getCompte() {
        return compte;
    }

    public static void setCompte(String compte) {
        PaymentRequest.compte = compte;
    }
}
class PaymentResult{
    private static StatutPaiement statut;
    private static String reference;

    public PaymentResult(StatutPaiement statut, String reference){
        PaymentResult.reference = reference;
        PaymentResult.statut = StatutPaiement.INITIE;
    }

    public static StatutPaiement getStatut() {
        return statut;
    }

    public static void setStatut(StatutPaiement statut) {
        PaymentResult.statut = statut;
    }

    public static String getReference() {
        return reference;
    }

    public static void setReference(String reference) {
        PaymentResult.reference = reference;
    }
}

interface PaymentProvider{

}

public class Main {
    public static void main(String[] args) {

    }
}