// Java Program to implement
// longest remaining time first
import java.util.*;

class GFG 
{

// creating a class of a process
static class process {
	int processno;
	int AT;
	int BT;

	// for backup purpose to print in last
	int BTbackup;
	int WT;
	int TAT;
	int CT;
}

static process[] p = new process[4];

// variable to find the total time
static int totaltime = 0;
static int prefinaltotal = 0;

// finding the largest Arrival Time among all the
// available process at that time
static int findlargest(int at)
{
	int max = 0, i;
	for (i = 0; i < 4; i++) {
	if (p[i].AT <= at) {
		if (p[i].BT > p[max].BT)
		max = i;
	}
	}

	// returning the index of the process having the
	// largest BT
	return max;
}

// function to find the completion time of each process
static void findCT()
{

	int index;
	int flag = 0;
	int i = p[0].AT;
	while (true) {
	if (i <= 4) {
		index = findlargest(i);
	}

	else
		index = findlargest(4);
	System.out.print("Process executing at time "
					+ totaltime + " is: P"
					+ (index + 1) + "\t");

	p[index].BT -= 1;
	totaltime += 1;
	i++;

	if (p[index].BT == 0) {
		p[index].CT = totaltime;
		System.out.println(
		" Process P" + p[index].processno
		+ " is completed at " + totaltime);
	}
	System.out.println();

	// loop termination condition
	if (totaltime == prefinaltotal)
		break;
	}
}

public static void main(String[] args)
{
	int i;

	// initializing the process number
	for (i = 0; i < 4; i++) {
	p[i] = new process();
	p[i].processno = i + 1;
	}

	for (i = 0; i < 4; i++) // taking AT
	{
	p[i].AT = i + 1;
	}

	for (i = 0; i < 4; i++) {

	// assigning {2, 4, 6, 8} as Burst Time to the
	// processes backup for displaying the output in
	// last calculating total required time for
	// terminating the function().
	p[i].BT = 2 * (i + 1);
	p[i].BTbackup = p[i].BT;
	prefinaltotal += p[i].BT;
	}

	// displaying the process before executing
	System.out.print("PNo\tAT\tBT\n");

	for (i = 0; i < 4; i++) {
	System.out.print(p[i].processno + "\t");
	System.out.print(p[i].AT + "\t");
	System.out.println(p[i].BT + "\t");
	}
	System.out.println();
	Arrays.sort(p, (process p1, process p2) -> {
	return p1.AT - p2.AT;
	});

	// calculating initial time when execution starts
	totaltime += p[0].AT;

	// calculating to terminate loop
	prefinaltotal += p[0].AT;
	findCT();
	int totalWT = 0;
	int totalTAT = 0;
	for (i = 0; i < 4; i++) {
	// since, TAT = CT - AT
	p[i].TAT = p[i].CT - p[i].AT;
	p[i].WT = p[i].TAT - p[i].BTbackup;

	// finding total waiting time
	totalWT += p[i].WT;

	// finding total turn around time
	totalTAT += p[i].TAT;
	}

	System.out.print(
	"After execution of all processes ... \n");

	// after all process executes
	System.out.print("PNo\tAT\tBT\tCT\tTAT\tWT\n");

	for (i = 0; i < 4; i++) {
	System.out.print(p[i].processno + "\t");
	System.out.print(p[i].AT + "\t");
	System.out.print(p[i].BTbackup + "\t");
	System.out.print(p[i].CT + "\t");
	System.out.print(p[i].TAT + "\t");
	System.out.println(p[i].WT + "\t");
	}

	System.out.println();
	System.out.println("Total TAT = " + totalTAT);
	System.out.println("Average TAT = "
					+ (totalTAT / 4.0));
	System.out.println("Total WT = " + totalWT);
	System.out.println("Average WT = " + totalWT / 4.0);
}
}

// This code is contributed by Karandeep Singh
