interface User {
    id: number;
    name: string;
    email: string;
    password: string;
    type: 'admin' | 'patient' | 'doctor';
    active: boolean;
}
interface Admin extends User {
    type: 'admin';
}
interface Patient extends User {
    type: 'patient';
    ssn: number;
    birth: Date;
}
interface Doctor extends User {
    type: 'doctor';
    specialty: string;
    tel: string;
}
export type { User, Admin, Patient, Doctor };
//# sourceMappingURL=user_types.d.ts.map