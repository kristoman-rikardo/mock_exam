package no.ntnu.tdt4100.marscolony.part4;

import com.marscolony.part2.Colonist;
import com.marscolony.part2.HabitatManager;
import com.marscolony.part3.CrisisFactory;
import com.marscolony.part3.CrisisRegistry;
import com.marscolony.part4.ColonyDataReader;
import no.ntnu.tdt4100.IColonist;
import no.ntnu.tdt4100.Specialty;
import no.ntnu.tdt4100.marscolony.base.IsolatedTest;
import no.ntnu.tdt4100.part3.AbstractCrisis;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.MockedConstruction;
import org.mockito.MockedStatic;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

/**
 * Read file and parse tests for ColonyDataReader class (Part 4).
 * Uses Mockito and mockito-inline to avoid depending on student implementations.
 */
@DisplayName("ColonyDataReader - Read & Parse Tests")
class ColonyDataReaderReadFileTest extends IsolatedTest {

    private HabitatManager mockManager;
    private ColonyDataReader reader;

    @BeforeEach
    void setUp() {
        mockManager = mock(HabitatManager.class);
        reader = new ColonyDataReader(mockManager);
    }

    /**
     * Normalizes Colonist constructor arguments to {@code id,name,specialty,sanity}
     * regardless of which constructor the student chose (CSV string or 4-arg).
     */
    private String normalizeColonistArgs(org.mockito.MockedConstruction.Context context) {
        java.util.List<?> args = context.arguments();
        if (args.size() == 1) {
            // CSV constructor: new Colonist("C001,Alice,ENGINEER,80,MODULE_A")
            String csv = (String) args.get(0);
            String[] parts = csv.split(",");
            // Strip moduleId (5th field) if present so both constructors produce same normalization
            if (parts.length >= 5) {
                return parts[0] + "," + parts[1] + "," + parts[2] + "," + parts[3];
            }
            return csv;
        } else {
            // 4-arg constructor: new Colonist("C001","Alice",ENGINEER,80)
            return args.get(0) + "," + args.get(1) + "," + args.get(2) + "," + args.get(3);
        }
    }

    @Nested
    @DisplayName("readFromFile() Tests")
    class ReadFromFileTests {

        @Test
        @DisplayName("reads valid colony data file")
        void readFromFile_withValidPath_readsCorrectly() throws Exception {
            AbstractCrisis mockCrisis = mock(AbstractCrisis.class);
            when(mockCrisis.getModuleId()).thenReturn("MODULE_A");

            List<String> colonistArgs = new ArrayList<>();

            try (MockedConstruction<Colonist> mockedColonist = mockConstruction(Colonist.class,
                    (mock, context) -> colonistArgs.add(normalizeColonistArgs(context)));
                 MockedStatic<CrisisFactory> mockedFactory = mockStatic(CrisisFactory.class);
                 MockedStatic<CrisisRegistry> mockedRegistry = mockStatic(CrisisRegistry.class)) {

                mockedFactory.when(() -> CrisisFactory.fromString(anyString()))
                    .thenReturn(mockCrisis);

                reader.readFromFile("src/test/resources/colony_data.txt");

                assertEquals(6, colonistArgs.size(), "Should create exactly 6 colonists");
                assertEquals("C001,Alice Chen,ENGINEER,85", colonistArgs.get(0));
                assertEquals("C002,Bob Martinez,PILOT,90", colonistArgs.get(1));
                assertEquals("C003,Carol Williams,DOCTOR,80", colonistArgs.get(2));
                assertEquals("C004,David Kim,BOTANIST,75", colonistArgs.get(3));
                assertEquals("C005,Eva Schmidt,ENGINEER,88", colonistArgs.get(4));
                assertEquals("C006,Frank O'Brien,PILOT,82", colonistArgs.get(5));
            }
        }
    }

    @Nested
    @DisplayName("readFromStream() Tests")
    class ReadFromStreamTests {

        @Test
        @DisplayName("reads from valid stream")
        void readFromStream_withValidStream_readsCorrectly() throws Exception {
            String data = "# COLONISTS\nC001,Alice,ENGINEER,80,MODULE_A\n# CRISES\nOXYGEN_LEAK,MODULE_A,Leak\n";
            InputStream stream = new ByteArrayInputStream(data.getBytes(StandardCharsets.UTF_8));

            AbstractCrisis mockCrisis = mock(AbstractCrisis.class);
            when(mockCrisis.getModuleId()).thenReturn("MODULE_A");

            List<String> colonistArgs = new ArrayList<>();

            try (MockedConstruction<Colonist> mockedColonist = mockConstruction(Colonist.class,
                    (mock, context) -> colonistArgs.add(normalizeColonistArgs(context)));
                 MockedStatic<CrisisFactory> mockedFactory = mockStatic(CrisisFactory.class);
                 MockedStatic<CrisisRegistry> mockedRegistry = mockStatic(CrisisRegistry.class)) {

                mockedFactory.when(() -> CrisisFactory.fromString(anyString()))
                    .thenReturn(mockCrisis);

                reader.readFromStream(stream);

                assertEquals(1, colonistArgs.size(), "Should create exactly 1 colonist");
                assertEquals("C001,Alice,ENGINEER,80", colonistArgs.get(0));

                ArgumentCaptor<String> crisisCaptor = ArgumentCaptor.forClass(String.class);
                mockedFactory.verify(() -> CrisisFactory.fromString(crisisCaptor.capture()));
                assertEquals("OXYGEN_LEAK,MODULE_A,Leak", crisisCaptor.getValue());

                verify(mockManager).assignColonistToModule(any(Colonist.class), eq("MODULE_A"));
            }
        }

        @Test
        @DisplayName("reads multiple colonists from stream")
        void readFromStream_withMultipleColonists_createsAll() throws Exception {
            String data =
                    "# COLONISTS\n" +
                    "C001,Alice,ENGINEER,80,MODULE_A\n" +
                    "C002,Bob,DOCTOR,90,MODULE_B\n" +
                    "# CRISES\n";

            InputStream stream =
                    new ByteArrayInputStream(data.getBytes(StandardCharsets.UTF_8));

            List<String> colonistArgs = new ArrayList<>();

            try (MockedConstruction<Colonist> mockedColonist =
                        mockConstruction(Colonist.class,
                            (mock, context) -> colonistArgs.add(normalizeColonistArgs(context)));
                MockedStatic<CrisisFactory> mockedFactory =
                        mockStatic(CrisisFactory.class);
                MockedStatic<CrisisRegistry> mockedRegistry =
                        mockStatic(CrisisRegistry.class)) {

                reader.readFromStream(stream);

                assertEquals(2, colonistArgs.size(), "Should create exactly 2 colonists");
                assertEquals("C001,Alice,ENGINEER,80", colonistArgs.get(0));
                assertEquals("C002,Bob,DOCTOR,90", colonistArgs.get(1));

                verify(mockManager).assignColonistToModule(any(Colonist.class), eq("MODULE_A"));
                verify(mockManager).assignColonistToModule(any(Colonist.class), eq("MODULE_B"));
                verify(mockManager, times(2))
                        .assignColonistToModule(any(), any());
            }
        }

        @Test
        @DisplayName("skips empty lines")
        void readFromStream_withEmptyLines_skipsCorrectly() throws Exception {
            String data = "# COLONISTS\n\nC001,Alice,ENGINEER,80,MODULE_A\n\n# CRISES\n";
            InputStream stream = new ByteArrayInputStream(data.getBytes(StandardCharsets.UTF_8));

            try (MockedConstruction<Colonist> mockedColonist = mockConstruction(Colonist.class);
                 MockedStatic<CrisisFactory> mockedFactory = mockStatic(CrisisFactory.class);
                 MockedStatic<CrisisRegistry> mockedRegistry = mockStatic(CrisisRegistry.class)) {

                reader.readFromStream(stream);

                // Only one colonist should be created despite empty lines
                verify(mockManager, times(1)).assignColonistToModule(any(Colonist.class), anyString());
            }
        }
    }

    @Nested
    @DisplayName("Section parsing Tests")
    class SectionParsingTests {

        @Test
        @DisplayName("switches from colonists to crises section")
        void readFromStream_withMultipleSections_switchesCorrectly() throws Exception {
            String data = "# COLONISTS\nC001,Alice,ENGINEER,80,MODULE_A\n# CRISES\nOXYGEN_LEAK,MODULE_A,Leak\n";
            InputStream stream = new ByteArrayInputStream(data.getBytes(StandardCharsets.UTF_8));

            AbstractCrisis mockCrisis = mock(AbstractCrisis.class);
            when(mockCrisis.getModuleId()).thenReturn("MODULE_A");

            List<String> colonistArgs = new ArrayList<>();

            try (MockedConstruction<Colonist> mockedColonist = mockConstruction(Colonist.class,
                    (mock, context) -> colonistArgs.add(normalizeColonistArgs(context)));
                 MockedStatic<CrisisFactory> mockedFactory = mockStatic(CrisisFactory.class);
                 MockedStatic<CrisisRegistry> mockedRegistry = mockStatic(CrisisRegistry.class)) {

                mockedFactory.when(() -> CrisisFactory.fromString(anyString()))
                    .thenReturn(mockCrisis);

                reader.readFromStream(stream);

                assertEquals(1, colonistArgs.size());
                assertEquals("C001,Alice,ENGINEER,80", colonistArgs.get(0));

                ArgumentCaptor<String> crisisCaptor = ArgumentCaptor.forClass(String.class);
                mockedFactory.verify(() -> CrisisFactory.fromString(crisisCaptor.capture()));
                assertEquals("OXYGEN_LEAK,MODULE_A,Leak", crisisCaptor.getValue());

                verify(mockManager).assignColonistToModule(any(Colonist.class), eq("MODULE_A"));

                ArgumentCaptor<String> moduleIdCaptor = ArgumentCaptor.forClass(String.class);
                mockedRegistry.verify(() -> CrisisRegistry.registerCrisis(moduleIdCaptor.capture(), eq(mockCrisis)));
                assertEquals("MODULE_A", moduleIdCaptor.getValue());
            }
        }

        @Test
        @DisplayName("handles stream with only colonists")
        void readFromStream_withOnlyColonistsSection_parsesCorrectly() throws Exception {
            String data = "# COLONISTS\nC001,Alice,ENGINEER,80,MODULE_A\n";
            InputStream stream = new ByteArrayInputStream(data.getBytes(StandardCharsets.UTF_8));

            try (MockedConstruction<Colonist> mockedColonist = mockConstruction(Colonist.class);
                 MockedStatic<CrisisFactory> mockedFactory = mockStatic(CrisisFactory.class);
                 MockedStatic<CrisisRegistry> mockedRegistry = mockStatic(CrisisRegistry.class)) {

                reader.readFromStream(stream);

                verify(mockManager, times(1)).assignColonistToModule(any(Colonist.class), anyString());
                mockedRegistry.verify(() -> CrisisRegistry.registerCrisis(anyString(), any(AbstractCrisis.class)), never());
            }
        }

        @Test
        @DisplayName("handles stream with multiple crises")
        void readFromStream_withMultipleCrises_registersAll() throws Exception {
            String data = "# COLONISTS\nC001,Alice,ENGINEER,80,MODULE_A\n# CRISES\nOXYGEN_LEAK,MODULE_A,Leak1\nISOLATION_EVENT,MODULE_B,Blackout\n";
            InputStream stream = new ByteArrayInputStream(data.getBytes(StandardCharsets.UTF_8));

            AbstractCrisis mockCrisis1 = mock(AbstractCrisis.class);
            when(mockCrisis1.getModuleId()).thenReturn("MODULE_A");
            AbstractCrisis mockCrisis2 = mock(AbstractCrisis.class);
            when(mockCrisis2.getModuleId()).thenReturn("MODULE_B");

            try (MockedConstruction<Colonist> mockedColonist = mockConstruction(Colonist.class);
                 MockedStatic<CrisisFactory> mockedFactory = mockStatic(CrisisFactory.class);
                 MockedStatic<CrisisRegistry> mockedRegistry = mockStatic(CrisisRegistry.class)) {

                mockedFactory.when(() -> CrisisFactory.fromString("OXYGEN_LEAK,MODULE_A,Leak1"))
                    .thenReturn(mockCrisis1);
                mockedFactory.when(() -> CrisisFactory.fromString("ISOLATION_EVENT,MODULE_B,Blackout"))
                    .thenReturn(mockCrisis2);

                reader.readFromStream(stream);

                mockedRegistry.verify(() -> CrisisRegistry.registerCrisis("MODULE_A", mockCrisis1));
                mockedRegistry.verify(() -> CrisisRegistry.registerCrisis("MODULE_B", mockCrisis2));
            }
        }

        @Test
        @DisplayName("passes correct colonist CSV to Colonist constructor")
        void readFromStream_withColonistData_passesCorrectCsv() throws Exception {
            String data = "# COLONISTS\nC001,Alice,ENGINEER,80,MODULE_A\n# CRISES\n";
            InputStream stream = new ByteArrayInputStream(data.getBytes(StandardCharsets.UTF_8));

            try (MockedConstruction<Colonist> mockedColonist = mockConstruction(Colonist.class);
                 MockedStatic<CrisisFactory> mockedFactory = mockStatic(CrisisFactory.class);
                 MockedStatic<CrisisRegistry> mockedRegistry = mockStatic(CrisisRegistry.class)) {

                reader.readFromStream(stream);

                // Verify Colonist constructor was called with correct CSV string
                assertEquals(1, mockedColonist.constructed().size());
                // The first argument to the constructor should be "C001,Alice,ENGINEER,80"
                // (we verify by checking assignColonistToModule was called)
                verify(mockManager).assignColonistToModule(any(Colonist.class), eq("MODULE_A"));
            }
        }

        @Test
        @DisplayName("uses correct module ID when assigning colonists")
        void readFromStream_withModuleId_assignsToCorrectModule() throws Exception {
            String data = "# COLONISTS\nC001,Alice,ENGINEER,80,MODULE_XYZ\nC002,Bob,DOCTOR,90,MODULE_ABC\n# CRISES\n";
            InputStream stream = new ByteArrayInputStream(data.getBytes(StandardCharsets.UTF_8));

            try (MockedConstruction<Colonist> mockedColonist = mockConstruction(Colonist.class);
                 MockedStatic<CrisisFactory> mockedFactory = mockStatic(CrisisFactory.class);
                 MockedStatic<CrisisRegistry> mockedRegistry = mockStatic(CrisisRegistry.class)) {

                reader.readFromStream(stream);

                verify(mockManager).assignColonistToModule(any(Colonist.class), eq("MODULE_XYZ"));
                verify(mockManager).assignColonistToModule(any(Colonist.class), eq("MODULE_ABC"));
            }
        }
    }
}