#include <stdio.h>
#include <mpi.h>

int main(int argc, char *argv[])
{
    int rank, size;
    int N;

    // Initialize MPI
    MPI_Init(&argc, &argv);

    // Get process rank and total processes
    MPI_Comm_rank(MPI_COMM_WORLD, &rank);
    MPI_Comm_size(MPI_COMM_WORLD, &size);

    // Input number of elements from user
    if (rank == 0)
    {
        printf("Enter number of elements: ");
        fflush(stdout);

        scanf("%d", &N);
    }

    // Broadcast N to all processes
    MPI_Bcast(&N, 1, MPI_INT, 0, MPI_COMM_WORLD);

    // Check if N is divisible by number of processes
    if (N % size != 0)
    {
        if (rank == 0)
        {
            printf("Error: Number of elements must be divisible by number of processes.\n");
        }

        MPI_Finalize();
        return 0;
    }

    int chunk = N / size;

    int arr[N];
    int local_arr[chunk];

    // Input array elements
    if (rank == 0)
    {
        printf("Enter %d elements:\n", N);
        fflush(stdout);

        for (int i = 0; i < N; i++)
        {
            scanf("%d", &arr[i]);
        }
    }

    // Distribute array among all processes
    MPI_Scatter(arr, chunk, MPI_INT,
                local_arr, chunk, MPI_INT,
                0, MPI_COMM_WORLD);

    // Calculate local sum
    int local_sum = 0;

    for (int i = 0; i < chunk; i++)
    {
        local_sum += local_arr[i];
    }

    // Print local sums in order
    for (int i = 0; i < size; i++)
    {
        if (rank == i)
        {
            printf("Local sum at rank %d = %d\n", rank, local_sum);
            fflush(stdout);
        }

        MPI_Barrier(MPI_COMM_WORLD);
    }

    // Calculate final sum using reduction
    int final_sum = 0;

    MPI_Reduce(&local_sum, &final_sum,
               1, MPI_INT, MPI_SUM,
               0, MPI_COMM_WORLD);

    // Print final sum
    if (rank == 0)
    {
        printf("Final Sum = %d\n", final_sum);
    }

    // End MPI
    MPI_Finalize();

    return 0;
}
