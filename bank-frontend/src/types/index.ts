// ─── Domain Types ────────────────────────────────────────────────────────────

export type AccountType = 'CHECKING' | 'SAVINGS'
export type AccountStatus = 'ACTIVE' | 'INACTIVE' | 'CLOSED'
export type TransactionType = 'DEPOSIT' | 'WITHDRAWAL' | 'TRANSFER_OUT' | 'TRANSFER_IN'
export type TransactionStatus = 'COMPLETED' | 'FAILED'
export type CustomerType = 'INDIVIDUAL' | 'CORPORATE'
export type KycStatus = 'PENDING' | 'VERIFIED' | 'REJECTED'
export type BranchType = 'BRANCH' | 'HQ' | 'DIGITAL'
export type EmployeeStatus = 'ACTIVE' | 'INACTIVE' | 'TERMINATED'
export type ContactType = 'PHONE' | 'EMAIL' | 'WHATSAPP' | 'FAX'
export type AddressType = 'HOME' | 'WORK' | 'MAILING'
export type DocumentType = 'PASSPORT' | 'NATIONAL_ID' | 'DRIVING_LICENSE' | 'UTILITY_BILL'
export type DocumentStatus = 'PENDING' | 'VERIFIED' | 'REJECTED' | 'EXPIRED'

export interface Customer {
  id: string
  email: string
  firstName: string
  lastName: string
  fullName: string
  phone?: string
  dateOfBirth?: string
  address?: string
  nationalId?: string
  customerType: CustomerType
  kycStatus: KycStatus
  segment?: string
  active: boolean
  createdAt: string
  updatedAt: string
}

export interface CustomerContact {
  id: string
  contactType: ContactType
  value: string
  primary: boolean
}

export interface CustomerAddress {
  id: string
  addressType: AddressType
  street: string
  city: string
  state?: string
  postalCode?: string
  country: string
  primary: boolean
}

export interface CustomerDocument {
  id: string
  documentType: DocumentType
  documentNumber?: string
  fileName?: string
  docStatus: DocumentStatus
  expiresAt?: string
}

export interface Branch {
  id: string
  code: string
  name: string
  branchType: BranchType
  street?: string
  city?: string
  state?: string
  postalCode?: string
  country: string
  phone?: string
  email?: string
  managerId?: string
  active: boolean
  createdAt: string
  updatedAt: string
}

export interface Employee {
  id: string
  employeeCode: string
  firstName: string
  lastName: string
  fullName: string
  email: string
  phone?: string
  position?: string
  department?: string
  branchId?: string
  branchName?: string
  userId?: string
  hireDate?: string
  empStatus: EmployeeStatus
  createdAt: string
  updatedAt: string
}

export interface Account {
  id: string
  customerId: string
  customerName: string
  accountNumber: string
  accountType: AccountType
  status: AccountStatus
  balance: number
  currency: string
  createdAt: string
  updatedAt: string
}

export interface Transaction {
  id: string
  accountId: string
  accountNumber: string
  referenceAccountId?: string
  referenceAccountNumber?: string
  transactionType: TransactionType
  status: TransactionStatus
  amount: number
  currency: string
  description?: string
  referenceNumber: string
  createdAt: string
}

export interface PageResponse<T> {
  content: T[]
  page: number
  size: number
  totalElements: number
  totalPages: number
  last: boolean
}

// ─── Request Types ────────────────────────────────────────────────────────────

export interface CreateCustomerRequest {
  email: string
  firstName: string
  lastName: string
  phone?: string
  dateOfBirth?: string
  address?: string
  nationalId?: string
  customerType?: CustomerType
  segment?: string
}

export interface UpdateCustomerRequest {
  firstName?: string
  lastName?: string
  phone?: string
  dateOfBirth?: string
  address?: string
  nationalId?: string
  segment?: string
}

export interface CreateBranchRequest {
  code: string
  name: string
  branchType?: BranchType
  street?: string
  city?: string
  state?: string
  postalCode?: string
  country?: string
  phone?: string
  email?: string
}

export interface UpdateBranchRequest {
  name?: string
  street?: string
  city?: string
  state?: string
  postalCode?: string
  country?: string
  phone?: string
  email?: string
  managerId?: string
  active?: boolean
}

export interface CreateEmployeeRequest {
  firstName: string
  lastName: string
  email: string
  phone?: string
  position?: string
  department?: string
  branchId?: string
  hireDate?: string
}

export interface UpdateEmployeeRequest {
  firstName?: string
  lastName?: string
  phone?: string
  position?: string
  department?: string
  branchId?: string
  empStatus?: EmployeeStatus
}

export interface CreateAccountRequest {
  customerId: string
  accountType: AccountType
  currency?: string
}

export interface CreateTransactionRequest {
  accountId: string
  type: 'DEPOSIT' | 'WITHDRAWAL' | 'TRANSFER_OUT'
  amount: number
  description?: string
  targetAccountId?: string
}

export interface UpdateAccountStatusRequest {
  status: AccountStatus
}

// ─── API Error ────────────────────────────────────────────────────────────────

export interface ApiError {
  timestamp: string
  status: number
  error: string
  message: string
  fieldErrors?: { field: string; message: string }[]
}
