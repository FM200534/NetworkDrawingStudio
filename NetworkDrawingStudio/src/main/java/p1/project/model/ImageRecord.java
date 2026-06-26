package p1.project.model;

/*
 ============================================
            IMAGE RECORD
 ============================================

 Gotowiec z drugiego kolokwium.

 Reprezentuje rekord zapisany w bazie.

 path

↓

ścieżka pliku

 size

↓

rozmiar filtra

 delay

↓

czas działania algorytmu

 ============================================
 */

public record ImageRecord(

        String path,

        int size,

        long delay

) {}