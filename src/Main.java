import entities.Nota;

void main() {
    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    Nota notas = new Nota();

    IO.print("Nome do aluno: ");
    notas.name = sc.nextLine();
    IO.print("Primeira nota: ");
    notas.gradeOne = sc.nextDouble();
    IO.print("Segunda nota: ");
    notas.gradeTwo = sc.nextDouble();
    IO.print("Terceira nota: ");
    notas.gradeThree = sc.nextDouble();

    IO.println("\nFINAL GRADE = " + String.format("%.2f", notas.FinalGrade()));
    IO.println(notas.ResultGrade());
}
