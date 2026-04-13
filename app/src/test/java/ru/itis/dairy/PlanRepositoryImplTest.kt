import io.mockk.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4
import ru.itis.dairy.data.database.dao.PlanDAO
import ru.itis.dairy.data.database.entities.PlanEntity
import ru.itis.dairy.data.mapper.toPlan
import ru.itis.dairy.data.mapper.toPlanEntity
import ru.itis.dairy.data.repository.PlanRepositoryImpl
import ru.itis.dairy.domain.model.Plan
import java.time.LocalDateTime

@ExperimentalCoroutinesApi
@RunWith(JUnit4::class)
class PlanRepositoryImplTest {

    private lateinit var repository: PlanRepositoryImpl
    private lateinit var mockPlanDao: PlanDAO
    private val testDispatcher = UnconfinedTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        mockPlanDao = mockk()
        repository = PlanRepositoryImpl(
            planDAO = mockPlanDao,
            ioDispatcher = testDispatcher
        )
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
        unmockkAll()
    }

    @Test
    fun `getPlansByDate should return mapped plans from DAO`() = runTest {
        val testTimestamp = 123456789L
        val testPlanEntities = listOf(
            PlanEntity(
                id = 1, name = "Test Plan",
                dateStart = 1753445700L,
                dateFinish = 1753447800L,
                description = "Description",
            ),
            PlanEntity(
                id = 2, name = "Test Plan 2",
                dateStart = 1753446720L,
                dateFinish = 1753450320L,
                description = "Описане",
            )
        )
        val expectedPlans = testPlanEntities.map { it.toPlan() }

        coEvery { mockPlanDao.getPlansByDate(testTimestamp) } returns testPlanEntities

        val result = repository.getPlansByDate(testTimestamp)

        assert(result == expectedPlans)
        coVerify { mockPlanDao.getPlansByDate(testTimestamp) }
    }

    @Test
    fun `getPlansByDate should return empty list when DAO returns null`() = runTest {
        val testTimestamp = 123456789L
        coEvery { mockPlanDao.getPlansByDate(testTimestamp) } returns null

        val result = repository.getPlansByDate(testTimestamp)

        assert(result.isEmpty())
    }

    @Test
    fun `savePlan should delegate to DAO with converted entity`() = runTest {
        val testPlan = Plan(
            id = 1,
            name = "Test Plan",
            dateStart = LocalDateTime.now(),
            dateFinish = LocalDateTime.now().plusHours(1),
            description = "Test description"
        )
        val testEntity = testPlan.toPlanEntity()

        coJustRun { mockPlanDao.savePlan(any()) }

        repository.savePlan(testPlan)

        coVerify { mockPlanDao.savePlan(testEntity) }
    }

    @Test
    fun `getPlanById should return mapped plan from DAO`() = runTest {
        val testId = 1L
        val testEntity = PlanEntity(
            id = testId, name = "Test Plan",
            dateStart = 1753445700L,
            dateFinish = 1753447800L,
            description = "Description"
        )
        val expectedPlan = testEntity.toPlan()

        coEvery { mockPlanDao.getPlanById(testId) } returns testEntity

        val result = repository.getPlanById(testId)

        assert(result == expectedPlan)
        coVerify { mockPlanDao.getPlanById(testId) }
    }

    @Test(expected = NullPointerException::class)
    fun `getPlanById should throw when DAO returns null`() = runTest {
        val testId = 1L
        coEvery { mockPlanDao.getPlanById(testId) } returns null

        repository.getPlanById(testId)
    }
}