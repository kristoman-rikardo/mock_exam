package no.ntnu.tdt4100.marscolony.part5;

import no.ntnu.tdt4100.IColonist;
import no.ntnu.tdt4100.IHabitatManager;
import no.ntnu.tdt4100.Specialty;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.marscolony.part5.SpecialistRepairService;

import java.util.List;

import static org.mockito.Mockito.*;

class SpecialistRepairServiceTest {

    private IHabitatManager habitatManager;
    private SpecialistRepairService repairService;

    @BeforeEach
    void setUp() {
        habitatManager = mock(IHabitatManager.class);
        repairService = new SpecialistRepairService();
    }

    @Test
    void repairModuleOxygen_setsTo100_whenEngineerPresent() {
        IColonist engineer = mock(IColonist.class);
        when(engineer.getSpecialty()).thenReturn(Specialty.ENGINEER);
        when(habitatManager.getColonistsInModule("MOD_A")).thenReturn(List.of(engineer));

        repairService.repairModuleOxygen(habitatManager, "MOD_A");

        verify(habitatManager).setOxygenLevel("MOD_A", 100.0);
    }

    @Test
    void repairModuleOxygen_adds10_whenNoEngineerPresent() {
        IColonist botanist = mock(IColonist.class);
        when(botanist.getSpecialty()).thenReturn(Specialty.BOTANIST);
        when(habitatManager.getColonistsInModule("MOD_A")).thenReturn(List.of(botanist));
        when(habitatManager.getOxygenLevel("MOD_A")).thenReturn(80.0);

        repairService.repairModuleOxygen(habitatManager, "MOD_A");

        verify(habitatManager).setOxygenLevel("MOD_A", 90.0);
    }

    @Test
    void repairColonistSanity_restores100_whenDoctorPresentAndColonistIsNotDoctor() {
        IColonist colonist = mock(IColonist.class);
        when(colonist.getSpecialty()).thenReturn(Specialty.PILOT);

        IColonist doctor = mock(IColonist.class);
        when(doctor.getSpecialty()).thenReturn(Specialty.DOCTOR);

        when(habitatManager.getColonistsInModule("MOD_A")).thenReturn(List.of(colonist, doctor));

        repairService.repairColonistSanity(habitatManager, "MOD_A", colonist);

        verify(colonist).restoreSanity(100);
    }

    @Test
    void repairColonistSanity_restores10_whenNoDoctorPresent() {
        IColonist colonist = mock(IColonist.class);
        when(colonist.getSpecialty()).thenReturn(Specialty.ENGINEER);
        when(habitatManager.getColonistsInModule("MOD_A")).thenReturn(List.of(colonist));

        repairService.repairColonistSanity(habitatManager, "MOD_A", colonist);

        verify(colonist).restoreSanity(10);
    }

    @Test
    void repairColonistSanity_restores10_whenColonistIsOnlyDoctor() {
        IColonist doctor = mock(IColonist.class);
        when(doctor.getSpecialty()).thenReturn(Specialty.DOCTOR);
        when(habitatManager.getColonistsInModule("MOD_A")).thenReturn(List.of(doctor));

        repairService.repairColonistSanity(habitatManager, "MOD_A", doctor);

        verify(doctor).restoreSanity(10);
    }

    @Test
    void repairColonistSanity_restores100_whenColonistIsDoctorButAnotherDoctorExists() {
        IColonist doctor1 = mock(IColonist.class);
        when(doctor1.getSpecialty()).thenReturn(Specialty.DOCTOR);

        IColonist doctor2 = mock(IColonist.class);
        when(doctor2.getSpecialty()).thenReturn(Specialty.DOCTOR);

        when(habitatManager.getColonistsInModule("MOD_A")).thenReturn(List.of(doctor1, doctor2));

        repairService.repairColonistSanity(habitatManager, "MOD_A", doctor1);

        verify(doctor1).restoreSanity(100);
    }
}
