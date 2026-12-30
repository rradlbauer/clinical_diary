interface HealthRecord {
    id: number;
    type: 'illness' | 'medication' | 'treatment' | 'vaccination';
    title: string;
    description: string;
    begin: Date;
    end?: Date | undefined;
    comments?: string;
}
interface IllnessRecord extends HealthRecord {
    severity: number;
    symptoms: string;
}
interface MedicationRecord extends HealthRecord {
    medicationName: string;
    dosage: string;
    prescribedBy?: string;
    cause?: number;
}
export type { HealthRecord, IllnessRecord, MedicationRecord };
declare const healthRecords: (HealthRecord | IllnessRecord | MedicationRecord)[];
export { healthRecords };
//# sourceMappingURL=record_types.d.ts.map